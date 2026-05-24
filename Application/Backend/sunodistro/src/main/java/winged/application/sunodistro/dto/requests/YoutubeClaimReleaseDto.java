package winged.application.sunodistro.dto.requests;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class YoutubeClaimReleaseDto {
    private Long userId;
    private Long artistId;
    private String artistName;
    private String releaseTitle;
    private String songTitle;
    private String youtubeVideoUrl;
    private String youtubeChannelUrl;
    private String distributorName;
    private String labelName;
    private String upc;
    private String isrc;
    private String email;
    private String phoneNumber;
    private Boolean acceptedTerms;
}
