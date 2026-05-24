package winged.application.sunodistro.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import tools.jackson.databind.ObjectMapper;
import winged.application.sunodistro.dto.requests.ArtistRequest;
import winged.application.sunodistro.dto.response.ApiResponse;
import winged.application.sunodistro.dto.response.ArtistResponse;
import winged.application.sunodistro.service.ArtistService;

import java.util.List;

@RestController
@RequestMapping("/api/artists")
@RequiredArgsConstructor
public class ArtistController {

    @Autowired
    private final ArtistService artistService;
    @Autowired
    private ObjectMapper objectMapper;

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ApiResponse<ArtistResponse>> createArtist(
            @RequestParam Long userId,
            @RequestPart("data") String data,
            @RequestPart(value = "image", required = false) MultipartFile image
    ) {
            ArtistRequest request = objectMapper.readValue(data, ArtistRequest.class);
        ArtistResponse artist = artistService.createArtist(userId,request,image);
            ApiResponse<ArtistResponse> response = ApiResponse.<ArtistResponse>builder()
                    .success(true)
                    .message("Artist Created successfully")
                    .data(artist)
                    .build();
            return ResponseEntity.ok(response);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<ApiResponse<List<ArtistResponse>>> getArtistsByUser(@PathVariable Long userId) {
        List<ArtistResponse> artists = artistService.getAllArtistsByUser(userId);
        ApiResponse<List<ArtistResponse>> response = ApiResponse.<List<ArtistResponse>>builder()
                .success(true)
                .message("Artists fetched successfully")
                .data(artists)
                .build();
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<ArtistResponse>>> getAllArtists() {
        List<ArtistResponse> artists = artistService.getAllArtists();
        ApiResponse<List<ArtistResponse>> response = ApiResponse.<List<ArtistResponse>>builder()
                .success(true)
                .message("All Artists fetched successfully")
                .data(artists)
                .build();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ArtistResponse>> getArtist(@PathVariable Long id) {
        ArtistResponse artist = artistService.getArtist(id);
        ApiResponse<ArtistResponse> response = ApiResponse.<ArtistResponse>builder()
                .success(true)
                .message("Artist fetched successfully")
                .data(artist)
                .build();
        return ResponseEntity.ok(response);
    }

    @PutMapping(value = "/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ApiResponse<ArtistResponse>> updateArtist(
            @PathVariable Long id,
            @RequestPart("data") String data,
            @RequestPart(value = "image", required = false) MultipartFile image
    ) throws Exception {
        ArtistRequest request = objectMapper.readValue(data, ArtistRequest.class);
        ArtistResponse artist = artistService.updateArtist(id, request, image);
        ApiResponse<ArtistResponse> response = ApiResponse.<ArtistResponse>builder()
                .success(true)
                .message("Artist updated successfully")
                .data(artist)
                .build();
        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{id}/deactivate")
    public ResponseEntity<ApiResponse<Object>> deactivateArtist(@PathVariable Long id) {
        artistService.deactivateArtist(id);
        ApiResponse<Object> response = ApiResponse.builder()
                .success(true)
                .message("Artist deactivated successfully")
                .data(null)
                .build();
        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{id}/activate")
    public ResponseEntity<ApiResponse<Object>> activateArtist(@PathVariable Long id) {
        artistService.activateArtist(id);
        ApiResponse<Object> response = ApiResponse.builder()
                .success(true)
                .message("Artist activated successfully")
                .data(null)
                .build();
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Object>> deleteArtist(@PathVariable Long id) {
        artistService.deleteArtist(id);
        ApiResponse<Object> response = ApiResponse.builder()
                .success(true)
                .message("Artist deleted successfully")
                .data(null)
                .build();
        return ResponseEntity.ok(response);
    }

}