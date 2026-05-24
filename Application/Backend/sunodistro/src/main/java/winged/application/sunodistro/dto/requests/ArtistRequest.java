package winged.application.sunodistro.dto.requests;

import lombok.Data;
import winged.application.sunodistro.entity.ArtistLinks;

import java.util.List;

@Data
public class ArtistRequest {

    private String name;
    private String imageUrl;
    private String email;
    private List<ArtistLinks> links;

}
