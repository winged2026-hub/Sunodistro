package winged.application.sunodistro.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import winged.application.sunodistro.dto.requests.OacRequestDto;
import winged.application.sunodistro.dto.response.ApiResponse;
import winged.application.sunodistro.entity.OacRequest;
import winged.application.sunodistro.enums.OacStatus;
import winged.application.sunodistro.service.OacRequestService;

import java.util.List;

@RestController
@RequestMapping("/api/oac")
@RequiredArgsConstructor
@CrossOrigin("*")
public class OacRequestController {

    private final OacRequestService service;

    // =========================
    // CREATE
    // =========================
    @PostMapping
    public ApiResponse<OacRequest> create(
            @RequestBody OacRequestDto dto
    ) {
        return service.create(dto);
    }

    // =========================
    // GET ALL
    // =========================
    @GetMapping
    public ApiResponse<List<OacRequest>> getAll() {
        return service.getAll();
    }

    // =========================
    // GET BY ID
    // =========================
    @GetMapping("/{id}")
    public ApiResponse<OacRequest> getById(
            @PathVariable Long id
    ) {
        return service.getById(id);
    }

    // =========================
    // GET BY USER ID
    // =========================
    @GetMapping("/user/{userId}")
    public ApiResponse<List<OacRequest>> getByUserId(
            @PathVariable Long userId
    ) {
        return service.getByUserId(userId);
    }

    // =========================
    // UPDATE STATUS
    // =========================
    @PutMapping("/{id}/status")
    public ApiResponse<OacRequest> updateStatus(
            @PathVariable Long id,

            @RequestParam OacStatus status,

            @RequestParam(required = false)
            String youtubeResponse,

            @RequestParam(required = false)
            String officialArtistChannelUrl,

            @RequestParam(required = false)
            String officialArtistChannelId
    ) {

        return service.updateStatus(
                id,
                status,
                youtubeResponse,
                officialArtistChannelUrl,
                officialArtistChannelId
        );
    }

    // =========================
    // UPDATE FULL REQUEST
    // =========================
    @PutMapping("/{id}")
    public ApiResponse<OacRequest> update(
            @PathVariable Long id,
            @RequestBody OacRequestDto dto
    ) {
        return service.update(id, dto);
    }

    // =========================
    // DELETE
    // =========================
    @DeleteMapping("/{id}")
    public ApiResponse<String> delete(
            @PathVariable Long id
    ) {
        return service.delete(id);
    }
}
