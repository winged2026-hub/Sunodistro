package winged.application.sunodistro.serviceImpl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import winged.application.sunodistro.config.FileUploadUtil;
import winged.application.sunodistro.dto.requests.ReleaseRequest;
import winged.application.sunodistro.dto.requests.TrackRequest;
import winged.application.sunodistro.dto.response.ReleaseResponse;
import winged.application.sunodistro.entity.*;
import winged.application.sunodistro.enums.ReleaseType;
import winged.application.sunodistro.mapper.ReleaseMapper;
import winged.application.sunodistro.repository.*;
import winged.application.sunodistro.service.ReleaseService;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ReleaseServiceImpl implements ReleaseService {

    private final ReleaseRepository releaseRepository;
    private final ArtistRepository artistRepository;
    private final UserSubscriptionRepository subscriptionRepository;

    // =========================
    // ✅ CREATE RELEASE
    // =========================
    @Override
    @Transactional
    public ReleaseResponse createRelease(
            Long artistId,
            ReleaseRequest request,
            MultipartFile artwork,
            List<MultipartFile> audioFiles
    ) {

        Artist artist = artistRepository.findById(artistId)
                .orElseThrow(() -> new RuntimeException("Artist not found"));

        User user = artist.getUser();

        // 🔥 SUBSCRIPTION CHECK
        UserSubscription subscription = subscriptionRepository.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Active subscription required"));

        int maxReleases = subscription.getPlan().getMaxReleases();
        long existingCount = releaseRepository.countByArtists(artist);

        if (maxReleases != -1 && existingCount >= maxReleases) {
            throw new RuntimeException("Release limit reached");
        }

        // 🔥 VALIDATIONS
        validateReleaseType(request);

        if (audioFiles == null || request.getTracks() == null ||
                audioFiles.size() != request.getTracks().size()) {

            throw new RuntimeException("Audio files must match track count");
        }

        // 🔥 UPLOAD ARTWORK
        String artworkPath = null;
        if (artwork != null && !artwork.isEmpty()) {
            artworkPath = FileUploadUtil.saveFile(artwork);
        }

        Release release = Release.builder()
                .releaseTitle(request.getReleaseTitle())
                .upc(request.getUpc())
                .artwork(artworkPath)
                .label(request.getLabel())
                .cLine(request.getCLine())
                .pLine(request.getPLine())
                .releaseType(request.getReleaseType())
                .releaseDate(request.getReleaseDate())
                .status("DRAFT")
                .createdAt(LocalDateTime.now())
                .artists(List.of(artist))
                .user(user)
                .build();

        List<Track> tracks = new ArrayList<>();

        for (int i = 0; i < request.getTracks().size(); i++) {

            TrackRequest t = request.getTracks().get(i);
            MultipartFile audio = audioFiles.get(i);

            String audioPath = FileUploadUtil.saveFile(audio);

            Track track = Track.builder()
                    .trackTitle(t.getTrackTitle())
                    .audioFileUrl(audioPath) // 🔒 IMMUTABLE
                    .aiSong(t.isAiSong())
                    .version(t.getVersion())
                    .isrc(t.getIsrc())
                    .trackNumber(i + 1)
                    .lyrics(t.getLyrics())
                    .producer(t.getProducer())
                    .publisher(t.getPublisher())
                    .explicitLyrics(t.isExplicitLyrics())
                    .genre(t.getGenre())
                    .musicMood(t.getMusicMood())
                    .language(t.getLanguage())
                    .release(release)
                    .build();

            // 🔥 MAP ARTISTS
            mapTrackArtists(track, t);

            tracks.add(track);
        }

        release.setTracks(tracks);

        // 🔥 AUTO PARENTAL ADVISORY
        release.setParentalAdvisory(
                tracks.stream().anyMatch(Track::isExplicitLyrics)
        );

        releaseRepository.save(release);

        return ReleaseMapper.toResponse(release);
    }

    // =========================
    // ✅ UPDATE RELEASE
    // =========================
    @Override
    @Transactional
    public ReleaseResponse updateRelease(
            Long releaseId,
            ReleaseRequest request,
            MultipartFile artwork
    ) {

        Release release = releaseRepository.findById(releaseId)
                .orElseThrow(() -> new RuntimeException("Release not found"));

        // 🔒 LOCK AFTER DISTRIBUTION
        if ("DISTRIBUTED".equals(release.getStatus())) {
            throw new RuntimeException("Cannot edit distributed release");
        }

        // 🔥 VALIDATE TYPE
        validateReleaseType(request);

        // 🔥 UPDATE ARTWORK
        if (artwork != null && !artwork.isEmpty()) {
            String path = FileUploadUtil.saveFile(artwork);
            release.setArtwork(path);
        }

        // 🔥 UPDATE RELEASE FIELDS
        release.setReleaseTitle(request.getReleaseTitle());
        release.setLabel(request.getLabel());
        release.setCLine(request.getCLine());
        release.setPLine(request.getPLine());
        release.setReleaseType(request.getReleaseType());
        release.setReleaseDate(request.getReleaseDate());
        release.setUpdatedAt(LocalDateTime.now());

        // ❌ DO NOT TOUCH AUDIO FILES
        // ❌ DO NOT RECREATE TRACKS

        if (request.getTracks() != null && !request.getTracks().isEmpty()) {

            List<Track> existingTracks = release.getTracks();

            if (existingTracks.size() != request.getTracks().size()) {
                throw new RuntimeException("Track count cannot be changed");
            }

            for (int i = 0; i < existingTracks.size(); i++) {

                Track track = existingTracks.get(i);
                TrackRequest t = request.getTracks().get(i);

                track.setTrackTitle(t.getTrackTitle());
                track.setAiSong(t.isAiSong());
                track.setVersion(t.getVersion());
                track.setIsrc(t.getIsrc());
                track.setLyrics(t.getLyrics());
                track.setProducer(t.getProducer());
                track.setPublisher(t.getPublisher());
                track.setExplicitLyrics(t.isExplicitLyrics());
                track.setGenre(t.getGenre());
                track.setMusicMood(t.getMusicMood());
                track.setLanguage(t.getLanguage());

                // 🔥 UPDATE ARTISTS
                mapTrackArtists(track, t);
            }
        }

        // 🔥 AUTO PARENTAL ADVISORY
        release.setParentalAdvisory(
                release.getTracks().stream().anyMatch(Track::isExplicitLyrics)
        );

        releaseRepository.save(release);

        return ReleaseMapper.toResponse(release);
    }

    // =========================
    // ✅ DELETE
    // =========================
    @Override
    public void deleteRelease(Long releaseId) {

        Release release = releaseRepository.findById(releaseId)
                .orElseThrow(() -> new RuntimeException("Release not found"));

        if ("DISTRIBUTED".equals(release.getStatus())) {
            throw new RuntimeException("Cannot delete distributed release");
        }

        releaseRepository.delete(release);
    }

    // =========================
    // ✅ FETCH
    // =========================
    @Override
    public List<ReleaseResponse> getReleasesByArtist(Long artistId) {
        Artist artist = artistRepository.findById(artistId)
                .orElseThrow(() -> new RuntimeException("Artist not found"));

        return releaseRepository.findByArtists(artist)
                .stream()
                .map(ReleaseMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<ReleaseResponse> getReleasesByUser(Long userId) {
        return releaseRepository.findByUserId(userId)
                .stream()
                .map(ReleaseMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<ReleaseResponse> getAllReleases() {
        return releaseRepository.findAll()
                .stream()
                .map(ReleaseMapper::toResponse)
                .collect(Collectors.toList());
    }

    // =========================
    // 🔥 HELPERS
    // =========================

    private void validateReleaseType(ReleaseRequest request) {

        if (request.getTracks() == null || request.getTracks().isEmpty()) {
            throw new RuntimeException("At least one track is required");
        }

        // Only enforce SINGLE
        if (request.getReleaseType() == ReleaseType.SINGLE &&
                request.getTracks().size() != 1) {
            throw new RuntimeException("Single must have exactly 1 track");
        }
    }

    private void mapTrackArtists(Track track, TrackRequest t) {

        if (t.getFeaturingIds() != null) {
            track.setFeaturing(artistRepository.findAllById(t.getFeaturingIds()));
        }

        if (t.getAuthorIds() != null) {
            track.setAuthor(artistRepository.findAllById(t.getAuthorIds()));
        }

        if (t.getComposerIds() != null) {
            track.setComposers(artistRepository.findAllById(t.getComposerIds()));
        }
    }
}