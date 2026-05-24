package winged.application.sunodistro.serviceImpl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import winged.application.sunodistro.dto.requests.OacRequestDto;
import winged.application.sunodistro.dto.response.ApiResponse;
import winged.application.sunodistro.entity.OacRequest;
import winged.application.sunodistro.enums.OacStatus;
import winged.application.sunodistro.repository.OacRequestRepository;
import winged.application.sunodistro.service.OacRequestService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OacRequestServiceImpl implements OacRequestService {

    private final OacRequestRepository repository;

    // =========================
    // CREATE
    // =========================
    @Override
    public ApiResponse<OacRequest> create(OacRequestDto dto) {

        OacRequest request = new OacRequest();

        request.setUserId(dto.getUserId());
        request.setArtistId(dto.getArtistId());

        request.setEmail(dto.getEmail());
        request.setPhoneNumber(dto.getPhoneNumber());

        request.setLinks(dto.getLinks());

        request.setInstagramUrl(dto.getInstagramUrl());
        request.setFacebookUrl(dto.getFacebookUrl());
        request.setWebsiteUrl(dto.getWebsiteUrl());

        request.setDistributorName(dto.getDistributorName());
        request.setLabelName(dto.getLabelName());

        request.setUpc(dto.getUpc());
        request.setIsrc(dto.getIsrc());

        request.setAcceptedTerms(dto.getAcceptedTerms());

        request.setStatus(OacStatus.PENDING);

        OacRequest saved = repository.save(request);

        return ApiResponse.<OacRequest>builder()
                .success(true)
                .message("OAC Request created successfully")
                .data(saved)
                .build();
    }

    // =========================
    // GET ALL
    // =========================
    @Override
    public ApiResponse<List<OacRequest>> getAll() {

        List<OacRequest> requests = repository.findAll();

        return ApiResponse.<List<OacRequest>>builder()
                .success(true)
                .message("OAC Requests fetched successfully")
                .data(requests)
                .build();
    }

    // =========================
    // GET BY ID
    // =========================
    @Override
    public ApiResponse<OacRequest> getById(Long id) {

        OacRequest request = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("OAC Request not found"));

        return ApiResponse.<OacRequest>builder()
                .success(true)
                .message("OAC Request fetched successfully")
                .data(request)
                .build();
    }

    // =========================
    // GET BY USER ID
    // =========================
    @Override
    public ApiResponse<List<OacRequest>> getByUserId(Long userId) {

        List<OacRequest> requests = repository.findByUserId(userId);

        return ApiResponse.<List<OacRequest>>builder()
                .success(true)
                .message("User OAC Requests fetched successfully")
                .data(requests)
                .build();
    }

    // =========================
    // UPDATE STATUS
    // =========================
    @Override
    public ApiResponse<OacRequest> updateStatus(
            Long id,
            OacStatus status,
            String youtubeResponse,
            String officialArtistChannelUrl,
            String officialArtistChannelId
    ) {

        OacRequest request = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("OAC Request not found"));

        request.setStatus(status);

        request.setYoutubeResponse(youtubeResponse);

        request.setOfficialArtistChannelUrl(officialArtistChannelUrl);

        request.setOfficialArtistChannelId(officialArtistChannelId);

        OacRequest updated = repository.save(request);

        return ApiResponse.<OacRequest>builder()
                .success(true)
                .message("OAC Request status updated successfully")
                .data(updated)
                .build();
    }

    // =========================
    // UPDATE
    // =========================
    @Override
    public ApiResponse<OacRequest> update(
            Long id,
            OacRequestDto dto
    ) {

        OacRequest request = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("OAC Request not found"));

        request.setEmail(dto.getEmail());
        request.setPhoneNumber(dto.getPhoneNumber());

        request.setLinks(dto.getLinks());

        request.setInstagramUrl(dto.getInstagramUrl());
        request.setFacebookUrl(dto.getFacebookUrl());
        request.setWebsiteUrl(dto.getWebsiteUrl());

        request.setDistributorName(dto.getDistributorName());
        request.setLabelName(dto.getLabelName());

        request.setUpc(dto.getUpc());
        request.setIsrc(dto.getIsrc());

        request.setAcceptedTerms(dto.getAcceptedTerms());

        OacRequest updated = repository.save(request);

        return ApiResponse.<OacRequest>builder()
                .success(true)
                .message("OAC Request updated successfully")
                .data(updated)
                .build();
    }

    // =========================
    // DELETE
    // =========================
    @Override
    public ApiResponse<String> delete(Long id) {

        OacRequest request = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("OAC Request not found"));

        repository.delete(request);

        return ApiResponse.<String>builder()
                .success(true)
                .message("OAC Request deleted successfully")
                .data("Deleted")
                .build();
    }
}