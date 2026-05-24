package winged.application.sunodistro.dto.response;

import lombok.Builder;
import lombok.Data;
import winged.application.sunodistro.entity.Artist;
import winged.application.sunodistro.entity.Track;
import winged.application.sunodistro.enums.ReleaseType;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
public class ReleaseResponse {

    private Long id;
    private String artwork;
    private String releaseTitle;
    private String upc;

    private String label;
    private String cLine;
    private String pLine;
    private boolean parentalAdvisory;

    private ReleaseType releaseType;
    private LocalDate releaseDate;

    private String status;

    private List<Long> artistIds;
    private List<String> artistNames;

    private List<TrackResponse> tracks;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}