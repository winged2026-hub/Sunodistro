package winged.application.sunodistro.mapper;

import winged.application.sunodistro.dto.response.TrackResponse;
import winged.application.sunodistro.entity.Track;

import java.util.List;
import java.util.stream.Collectors;

public class TrackMapper {

    public static TrackResponse toResponse(Track track) {

        return TrackResponse.builder()
                .id(track.getId())
                .trackTitle(track.getTrackTitle())
                .audioFileUrl(track.getAudioFileUrl())
                .version(track.getVersion())

                // ✅ Featuring
                .featuringIds(
                        track.getFeaturing() != null
                                ? track.getFeaturing().stream().map(a -> a.getId()).collect(Collectors.toList())
                                : List.of()
                )
                .featuringNames(
                        track.getFeaturing() != null
                                ? track.getFeaturing().stream().map(a -> a.getName()).collect(Collectors.toList())
                                : List.of()
                )

                // ✅ Authors
                .authorIds(
                        track.getAuthor() != null
                                ? track.getAuthor().stream().map(a -> a.getId()).collect(Collectors.toList())
                                : List.of()
                )
                .authorNames(
                        track.getAuthor() != null
                                ? track.getAuthor().stream().map(a -> a.getName()).collect(Collectors.toList())
                                : List.of()
                )

                // ✅ Composers
                .composerIds(
                        track.getComposers() != null
                                ? track.getComposers().stream().map(a -> a.getId()).collect(Collectors.toList())
                                : List.of()
                )
                .composerNames(
                        track.getComposers() != null
                                ? track.getComposers().stream().map(a -> a.getName()).collect(Collectors.toList())
                                : List.of()
                )

                .producer(track.getProducer())
                .publisher(track.getPublisher())
                .explicitLyrics(track.isExplicitLyrics())
                .genre(track.getGenre())
                .musicMood(track.getMusicMood())
                .language(track.getLanguage())

                // ✅ Avoid recursion
                .releaseId(
                        track.getRelease() != null ? track.getRelease().getId() : null
                )

                .build();
    }
}