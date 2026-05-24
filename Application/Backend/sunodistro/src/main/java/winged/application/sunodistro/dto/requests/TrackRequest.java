package winged.application.sunodistro.dto.requests;

import lombok.Data;
import winged.application.sunodistro.entity.Artist;

import java.util.List;

@Data
public class TrackRequest {

    private String trackTitle;
    private boolean aiSong;
    private String version;
    private String isrc;
    private Integer trackNumber;
    private String lyrics;

    private List<Long> featuringIds;
    private List<Long> authorIds;
    private List<Long> composerIds;

    private String producer;
    private String publisher;

    private boolean explicitLyrics;
    private String genre;
    private String musicMood;
    private String language;
}
