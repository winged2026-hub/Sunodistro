package winged.application.sunodistro.service;

import winged.application.sunodistro.dto.requests.YoutubeClaimReleaseDto;
import winged.application.sunodistro.dto.response.ApiResponse;
import winged.application.sunodistro.entity.YoutubeClaimRelease;
import winged.application.sunodistro.enums.ClaimReleaseStatus;
import java.util.List;

public interface YoutubeClaimReleaseService {

    ApiResponse<YoutubeClaimRelease> create(
            YoutubeClaimReleaseDto dto
    );

    ApiResponse<List<YoutubeClaimRelease>> getAll();

    ApiResponse<YoutubeClaimRelease> getById(Long id);

    ApiResponse<List<YoutubeClaimRelease>> getByUserId(Long userId);

    ApiResponse<YoutubeClaimRelease> update(
            Long id,
            YoutubeClaimReleaseDto dto
    );

    ApiResponse<YoutubeClaimRelease> updateStatus(
            Long id,
            ClaimReleaseStatus status,
            String adminResponse
    );

    ApiResponse<String> delete(Long id);
}

