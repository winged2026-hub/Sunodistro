package winged.application.sunodistro.dto.response;

import lombok.Builder;
import lombok.Data;
import winged.application.sunodistro.entity.ArtistLinks;

import java.util.List;

@Data
@Builder
public class ArtistResponse {

    private Long id;
    private String name;
    private String imageUrl;
    private String email;
    private List<ArtistLinks> links;
}