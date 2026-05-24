package winged.application.sunodistro.serviceImpl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import winged.application.sunodistro.config.FileUploadUtil;
import winged.application.sunodistro.dto.response.TrackResponse;
import winged.application.sunodistro.entity.Release;
import winged.application.sunodistro.entity.Track;
import winged.application.sunodistro.mapper.TrackMapper;
import winged.application.sunodistro.repository.ReleaseRepository;
import winged.application.sunodistro.repository.TrackRepository;
import winged.application.sunodistro.service.TrackService;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TrackServiceImpl implements TrackService {

    private final TrackRepository trackRepository;
    private final ReleaseRepository releaseRepository;

    @Override
    public TrackResponse uploadTrack(Long releaseId, Track trackData , MultipartFile file) {

        Release release = releaseRepository.findById(releaseId)
                .orElseThrow(() -> new RuntimeException("Release not found"));
            String fileUrl = FileUploadUtil.saveFile(file);

        Track track = Track.builder()
                .trackTitle(trackData.getTrackTitle())
                .audioFileUrl(trackData.getAudioFileUrl())
                .version(trackData.getVersion())
                .producer(trackData.getProducer())
                .publisher(trackData.getPublisher())
                .explicitLyrics(trackData.isExplicitLyrics())
                .genre(trackData.getGenre())
                .musicMood(trackData.getMusicMood())
                .language(trackData.getLanguage())
                .release(release) // 🔥 IMPORTANT
                .build();

            trackRepository.save(track);

            return TrackMapper.toResponse(track);
    }

    @Override
    public List<TrackResponse> getTracks(Long releaseId) {

        Release release = releaseRepository.findById(releaseId)
                .orElseThrow(() -> new RuntimeException("Release not found"));

        return trackRepository.findByRelease(release)
                .stream()
                .map(TrackMapper::toResponse)
                .collect(Collectors.toList());
    }

    private String generateISRC(){
        return "ISRC" + System.currentTimeMillis();
    }
}
