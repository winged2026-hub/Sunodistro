package winged.application.sunodistro.dto.requests;

import jakarta.persistence.*;
import lombok.Data;
import winged.application.sunodistro.entity.Artist;
import winged.application.sunodistro.entity.Track;
import winged.application.sunodistro.enums.ReleaseType;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class ReleaseRequest {

    private String releaseTitle;
    private String upc;

    private String label;
    private String cLine;
    private String pLine;
    private boolean parentalAdvisory;

    private ReleaseType releaseType;
    private LocalDate releaseDate;

    // ✅ artists by ID (clean)
    private List<Long> artistIds;

    // ✅ tracks
    private List<TrackRequest> tracks;
}