package winged.application.sunodistro.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import tools.jackson.databind.ObjectMapper;
import winged.application.sunodistro.dto.requests.ReleaseRequest;
import winged.application.sunodistro.dto.response.ApiResponse;
import winged.application.sunodistro.dto.response.ReleaseResponse;
import winged.application.sunodistro.service.ReleaseService;

import java.util.List;

@RestController
@RequestMapping("/api/releases")
@RequiredArgsConstructor
public class ReleaseController {

    private final ReleaseService releaseService;

    // ✅ CREATE RELEASE
    @PostMapping("/artist/{artistId}")
    public ResponseEntity<ApiResponse<ReleaseResponse>> createRelease(
            @PathVariable Long artistId,
            @RequestParam("data") String data,
            @RequestParam MultipartFile artwork,
            @RequestParam List<MultipartFile> audioFiles
    ) throws Exception {

        ObjectMapper mapper = new ObjectMapper();

        ReleaseRequest request = mapper.readValue(data, ReleaseRequest.class);

        ReleaseResponse response = releaseService.createRelease(
                artistId, request, artwork, audioFiles
        );

        return ResponseEntity.ok(
                ApiResponse.<ReleaseResponse>builder()
                        .success(true)
                        .message("Release created successfully")
                        .data(response)
                        .build()
        );
    }

    // ✅ UPDATE RELEASE
    @PutMapping("/update/{releaseId}")
    public ResponseEntity<ApiResponse<ReleaseResponse>> updateRelease(
            @PathVariable Long releaseId,
            @RequestParam("data") String data,
            @RequestParam(required = false) MultipartFile artwork
    ) throws Exception {

        ObjectMapper mapper = new ObjectMapper();
        ReleaseRequest request = mapper.readValue(data, ReleaseRequest.class);

        ReleaseResponse response = releaseService.updateRelease(
                releaseId, request, artwork
        );

        return ResponseEntity.ok(
                ApiResponse.<ReleaseResponse>builder()
                        .success(true)
                        .message("Release updated successfully")
                        .data(response)
                        .build()
        );
    }

    // ✅ GET BY USER
    @GetMapping("/user/{userId}")
    public ResponseEntity<ApiResponse<List<ReleaseResponse>>> getByUser(
            @PathVariable Long userId
    ) {
        List<ReleaseResponse> releases = releaseService.getReleasesByUser(userId);

        return ResponseEntity.ok(
                ApiResponse.<List<ReleaseResponse>>builder()
                        .success(true)
                        .message("Releases fetched successfully")
                        .data(releases)
                        .build()
        );
    }

    // ✅ GET BY ARTIST
    @GetMapping("/artist/{artistId}")
    public ResponseEntity<ApiResponse<List<ReleaseResponse>>> getByArtist(
            @PathVariable Long artistId
    ) {
        List<ReleaseResponse> releases = releaseService.getReleasesByArtist(artistId);

        return ResponseEntity.ok(
                ApiResponse.<List<ReleaseResponse>>builder()
                        .success(true)
                        .message("Artist releases fetched successfully")
                        .data(releases)
                        .build()
        );
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<ReleaseResponse>>> getAllReleases() {
        List<ReleaseResponse> releases = releaseService.getAllReleases();

        return ResponseEntity.ok(
                ApiResponse.<List<ReleaseResponse>>builder()
                        .success(true)
                        .message("All releases fetched successfully")
                        .data(releases)
                        .build()
        );
    }

    // ✅ DELETE RELEASE
    @DeleteMapping("/{releaseId}")
    public ResponseEntity<ApiResponse<Void>> deleteRelease(
            @PathVariable Long releaseId
    ) {
        releaseService.deleteRelease(releaseId);

        return ResponseEntity.ok(
                ApiResponse.<Void>builder()
                        .success(true)
                        .message("Release deleted successfully")
                        .data(null)
                        .build()
        );
    }
}