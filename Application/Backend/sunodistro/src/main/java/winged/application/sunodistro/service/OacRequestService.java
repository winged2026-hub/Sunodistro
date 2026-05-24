package winged.application.sunodistro.service;


import winged.application.sunodistro.dto.requests.OacRequestDto;
import winged.application.sunodistro.dto.response.ApiResponse;
import winged.application.sunodistro.entity.OacRequest;
import winged.application.sunodistro.enums.OacStatus;

import java.util.List;

public interface OacRequestService {

    ApiResponse<OacRequest> create(OacRequestDto dto);

    ApiResponse<List<OacRequest>> getAll();

    ApiResponse<OacRequest> getById(Long id);

    ApiResponse<List<OacRequest>> getByUserId(Long userId);

    ApiResponse<OacRequest> updateStatus(
            Long id,
            OacStatus status,
            String youtubeResponse,
            String officialArtistChannelUrl,
            String officialArtistChannelId
    );

    ApiResponse<OacRequest> update(
            Long id,
            OacRequestDto dto
    );

    ApiResponse<String> delete(Long id);
}