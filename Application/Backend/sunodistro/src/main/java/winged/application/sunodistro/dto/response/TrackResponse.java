package winged.application.sunodistro.dto.response;


import jakarta.persistence.*;
import lombok.Builder;
import lombok.Data;
import winged.application.sunodistro.entity.Artist;
import winged.application.sunodistro.entity.Release;

import java.util.List;

@Data
@Builder
public class TrackResponse {

    private Long id;
    private String trackTitle;
    private boolean aiSong;
    private String audioFileUrl;

    private String version;
    private String isrc;
    private Integer trackNumber;
    private String lyrics;

    private List<Long> featuringIds;
    private List<String> featuringNames;

    private List<Long> authorIds;
    private List<String> authorNames;

    private List<Long> composerIds;
    private List<String> composerNames;

    private String producer;
    private String publisher;

    private boolean explicitLyrics;
    private String genre;
    private String musicMood;
    private String language;

    private Long releaseId;
}