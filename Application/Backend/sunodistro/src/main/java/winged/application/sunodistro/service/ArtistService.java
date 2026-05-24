package winged.application.sunodistro.service;

import org.springframework.web.multipart.MultipartFile;
import winged.application.sunodistro.dto.requests.ArtistRequest;
import winged.application.sunodistro.dto.response.ArtistResponse;

import java.util.List;

public interface ArtistService {

    ArtistResponse createArtist(Long userId, ArtistRequest request, MultipartFile image);
    ArtistResponse updateArtist(Long artistId, ArtistRequest request, MultipartFile image);
    List<ArtistResponse> getAllArtistsByUser(Long userId);
    List<ArtistResponse> getAllArtists();
    ArtistResponse getArtist(Long id);
    void deactivateArtist(Long id);
    void activateArtist(Long id);
    void deleteArtist(Long id);
}