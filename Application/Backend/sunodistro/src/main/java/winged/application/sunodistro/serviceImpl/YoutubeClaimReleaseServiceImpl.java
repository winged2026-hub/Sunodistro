package winged.application.sunodistro.serviceImpl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import winged.application.sunodistro.dto.requests.YoutubeClaimReleaseDto;
import winged.application.sunodistro.dto.response.ApiResponse;
import winged.application.sunodistro.entity.YoutubeClaimRelease;
import winged.application.sunodistro.enums.ClaimReleaseStatus;
import winged.application.sunodistro.repository.YoutubeClaimReleaseRepository;
import winged.application.sunodistro.service.YoutubeClaimReleaseService;
import java.util.List;
@Service
@RequiredArgsConstructor
public class YoutubeClaimReleaseServiceImpl
        implements YoutubeClaimReleaseService {
    private final YoutubeClaimReleaseRepository repository;
    @Override
    public ApiResponse<YoutubeClaimRelease> create(
            YoutubeClaimReleaseDto dto
    ) {
        YoutubeClaimRelease release = new YoutubeClaimRelease();
        release.setUserId(dto.getUserId());
        release.setArtistId(dto.getArtistId());
        release.setArtistName(dto.getArtistName());
        release.setReleaseTitle(dto.getReleaseTitle());
        release.setSongTitle(dto.getSongTitle());
        release.setYoutubeVideoUrl(dto.getYoutubeVideoUrl());
        release.setYoutubeChannelUrl(dto.getYoutubeChannelUrl());
        release.setDistributorName(dto.getDistributorName());
        release.setLabelName(dto.getLabelName());
        release.setUpc(dto.getUpc());
        release.setIsrc(dto.getIsrc());
        release.setEmail(dto.getEmail());
        release.setPhoneNumber(dto.getPhoneNumber());
        release.setAcceptedTerms(dto.getAcceptedTerms());
        release.setStatus(ClaimReleaseStatus.PENDING);
        YoutubeClaimRelease saved = repository.save(release);
        return ApiResponse.<YoutubeClaimRelease>builder()
                .success(true)
                .message("Claim release request created successfully")
                .data(saved)
                .build();
    }
    @Override
    public ApiResponse<List<YoutubeClaimRelease>> getAll() {
        return ApiResponse.<List<YoutubeClaimRelease>>builder()
                .success(true)
                .message("Claim release requests fetched successfully")
                .data(repository.findAll())
                .build();
    }
    @Override
    public ApiResponse<YoutubeClaimRelease> getById(Long id) {
        YoutubeClaimRelease release = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Request not found"));
        return ApiResponse.<YoutubeClaimRelease>builder()
                .success(true)
                .message("Claim release request fetched successfully")
                .data(release)
                .build();
    }
    @Override
    public ApiResponse<List<YoutubeClaimRelease>> getByUserId(Long userId) {
        return ApiResponse.<List<YoutubeClaimRelease>>builder()
                .success(true)
                .message("User claim release requests fetched successfully")
                .data(repository.findByUserId(userId))
                .build();
    }
    @Override
    public ApiResponse<YoutubeClaimRelease> update(
            Long id,
            YoutubeClaimReleaseDto dto
    ) {
        YoutubeClaimRelease release = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Request not found"));
        release.setArtistId(dto.getArtistId());
        release.setArtistName(dto.getArtistName());
        release.setReleaseTitle(dto.getReleaseTitle());
        release.setSongTitle(dto.getSongTitle());
        release.setYoutubeVideoUrl(dto.getYoutubeVideoUrl());
        release.setYoutubeChannelUrl(dto.getYoutubeChannelUrl());
        release.setDistributorName(dto.getDistributorName());
        release.setLabelName(dto.getLabelName());
        release.setUpc(dto.getUpc());
        release.setIsrc(dto.getIsrc());
        release.setEmail(dto.getEmail());
        release.setPhoneNumber(dto.getPhoneNumber());
        release.setAcceptedTerms(dto.getAcceptedTerms());
        YoutubeClaimRelease updated = repository.save(release);
        return ApiResponse.<YoutubeClaimRelease>builder()
                .success(true)
                .message("Claim release request updated successfully")
                .data(updated)
                .build();
    }
    @Override
    public ApiResponse<YoutubeClaimRelease> updateStatus(
            Long id,
            ClaimReleaseStatus status,
            String adminResponse
    ) {
        YoutubeClaimRelease release = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Request not found"));
        release.setStatus(status);
        release.setAdminResponse(adminResponse);
        YoutubeClaimRelease updated = repository.save(release);
        return ApiResponse.<YoutubeClaimRelease>builder()
                .success(true)
                .message("Claim release status updated successfully")
                .data(updated)
                .build();
    }
    @Override
    public ApiResponse<String> delete(Long id) {
        YoutubeClaimRelease release = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Request not found"));
        repository.delete(release);
        return ApiResponse.<String>builder()
                .success(true)
                .message("Claim release request deleted successfully")
                .data("Deleted")
                .build();
    }
}

