package winged.application.sunodistro.mapper;
import winged.application.sunodistro.dto.response.ArtistResponse;
import winged.application.sunodistro.entity.Artist;

public class ArtistMapper {

    public static ArtistResponse toResponse(Artist artist){

        return ArtistResponse.builder()
                .id(artist.getId())
                .name(artist.getName())
                .imageUrl(artist.getImageUrl())
                .email(artist.getEmail())
                .links(artist.getLinks())
                .build();
    }
}
