package winged.application.sunodistro.service;

import org.springframework.web.multipart.MultipartFile;
import winged.application.sunodistro.dto.requests.ReleaseRequest;
import winged.application.sunodistro.dto.response.ReleaseResponse;

import java.util.List;

public interface ReleaseService {

    ReleaseResponse createRelease(
            Long artistId,
            ReleaseRequest request,
            MultipartFile artwork,
            List<MultipartFile> audioFiles
    );

    ReleaseResponse updateRelease(
            Long releaseId,
            ReleaseRequest request,
            MultipartFile artwork
    );

    List<ReleaseResponse> getReleasesByArtist(Long artistId);

    List<ReleaseResponse> getReleasesByUser(Long userId);
    List<ReleaseResponse> getAllReleases();

    void deleteRelease(Long releaseId);
}