package winged.application.sunodistro.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import winged.application.sunodistro.dto.requests.YoutubeClaimReleaseDto;
import winged.application.sunodistro.dto.response.ApiResponse;
import winged.application.sunodistro.entity.YoutubeClaimRelease;
import winged.application.sunodistro.enums.ClaimReleaseStatus;
import winged.application.sunodistro.service.YoutubeClaimReleaseService;
import java.util.List;
@RestController
@RequestMapping("/api/claim-release")
@RequiredArgsConstructor
@CrossOrigin("*")
public class YoutubeClaimReleaseController {
    private final YoutubeClaimReleaseService service;
    @PostMapping
    public ApiResponse<YoutubeClaimRelease> create(
            @RequestBody YoutubeClaimReleaseDto dto
    ) {
        return service.create(dto);
    }
    @GetMapping
    public ApiResponse<List<YoutubeClaimRelease>> getAll() {
        return service.getAll();
    }
    @GetMapping("/{id}")
    public ApiResponse<YoutubeClaimRelease> getById(
            @PathVariable Long id
    ) {
        return service.getById(id);
    }
    @GetMapping("/user/{userId}")
    public ApiResponse<List<YoutubeClaimRelease>> getByUserId(
            @PathVariable Long userId
    ) {
        return service.getByUserId(userId);
    }
    @PutMapping("/{id}")
    public ApiResponse<YoutubeClaimRelease> update(
            @PathVariable Long id,
            @RequestBody YoutubeClaimReleaseDto dto
    ) {
        return service.update(id, dto);
    }
    @PutMapping("/{id}/status")
    public ApiResponse<YoutubeClaimRelease> updateStatus(
            @PathVariable Long id,
            @RequestParam ClaimReleaseStatus status,
            @RequestParam(required = false) String adminResponse
    ) {
        return service.updateStatus(id, status, adminResponse);
    }
    @DeleteMapping("/{id}")
    public ApiResponse<String> delete(
            @PathVariable Long id
    ) {
        return service.delete(id);
    }
}