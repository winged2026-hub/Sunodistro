package winged.application.sunodistro.dto.requests;

import lombok.Getter;
import lombok.Setter;
import winged.application.sunodistro.entity.Link;

import java.util.List;

@Getter
@Setter
public class OacRequestDto {

    private Long userId;

    private Long artistId;

    private String email;

    private String phoneNumber;

    private List<Link> links;

    private String instagramUrl;

    private String facebookUrl;

    private String websiteUrl;

    private String distributorName;

    private String labelName;

    private String upc;

    private String isrc;

    private Boolean acceptedTerms;
}