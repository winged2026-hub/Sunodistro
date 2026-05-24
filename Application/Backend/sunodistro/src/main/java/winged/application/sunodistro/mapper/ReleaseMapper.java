package winged.application.sunodistro.mapper;
import winged.application.sunodistro.dto.response.ReleaseResponse;
import winged.application.sunodistro.entity.Release;

import java.util.stream.Collectors;

public class ReleaseMapper {

    public static ReleaseResponse toResponse(Release release) {

        return ReleaseResponse.builder()
                .id(release.getId())
                .artwork(release.getArtwork())
                .releaseTitle(release.getReleaseTitle())
                .upc(release.getUpc())
                .label(release.getLabel())
                .cLine(release.getCLine())
                .pLine(release.getPLine())
                .parentalAdvisory(release.isParentalAdvisory())
                .releaseType(release.getReleaseType())
                .status(release.getStatus())
                .releaseDate(release.getReleaseDate())

                // ✅ FIXED
                .artistIds(
                        release.getArtists() != null
                                ? release.getArtists()
                                .stream()
                                .map(artist -> artist.getId())
                                .collect(Collectors.toList())
                                : null
                )

                // ✅ FIXED
                .tracks(
                        release.getTracks() != null
                                ? release.getTracks()
                                .stream()
                                .map(TrackMapper::toResponse)
                                .collect(Collectors.toList())
                                : null
                )

                .createdAt(release.getCreatedAt())
                .updatedAt(release.getUpdatedAt())

                .build();
    }
}