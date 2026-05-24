package winged.application.sunodistro.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import tools.jackson.databind.ObjectMapper;
import winged.application.sunodistro.dto.requests.ArtistRequest;
import winged.application.sunodistro.dto.requests.RegisterRequest;
import winged.application.sunodistro.dto.response.ApiResponse;
import winged.application.sunodistro.dto.response.UserResponse;
import winged.application.sunodistro.service.UserService;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    @Autowired
    private final UserService userService;
    @Autowired
    private ObjectMapper objectMapper;

    @PostMapping(value = "/register", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ApiResponse<UserResponse>> register(
            @RequestPart(value = "data") String data,
            @RequestPart(value = "image", required = false) MultipartFile image
    ) {
        RegisterRequest request = objectMapper.readValue(data, RegisterRequest.class);
        UserResponse user = userService.register(request, image);
        ApiResponse<UserResponse> response = ApiResponse.<UserResponse>builder()
                .success(true)
                .message("User registered successfully")
                .data(user)
                .build();
        return ResponseEntity.ok(response);
    }


    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<UserResponse>> getUser(@PathVariable Long id) {
        UserResponse user = userService.getUser(id);
        ApiResponse<UserResponse> response = ApiResponse.<UserResponse>builder()
                .success(true)
                .message("User fetched successfully")
                .data(user)
                .build();
        return ResponseEntity.ok(response);
    }

//    @GetMapping("email/{email}")
//    public ResponseEntity<ApiResponse<UserResponse>> getByEmail(@PathVariable String email) {
//        UserResponse user = userService.getByEmail(email);
//        ApiResponse<UserResponse> response = ApiResponse.<UserResponse>builder()
//                .success(true)
//                .message("User fetched successfully")
//                .data(user)
//                .build();
//        return ResponseEntity.ok(response);
//    }

    @PutMapping(value = "/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ApiResponse<UserResponse>> updateUser(
            @PathVariable Long id,
            @RequestPart("data") String data,
            @RequestPart(value = "image", required = false) MultipartFile image
    ) throws Exception {
        RegisterRequest request = objectMapper.readValue(data, RegisterRequest.class);
        UserResponse user = userService.updateUser(id, request, image);
        ApiResponse<UserResponse> response = ApiResponse.<UserResponse>builder()
                .success(true)
                .message("User updated successfully")
                .data(user)
                .build();
        return ResponseEntity.ok(response);
    }


    @GetMapping
    public ResponseEntity<ApiResponse<List<UserResponse>>> getAllUsers() {
        List<UserResponse> users = userService.getAllUsers();
        ApiResponse<List<UserResponse>> response = ApiResponse.<List<UserResponse>>builder()
                .success(true)
                .message("Users fetched successfully")
                .data(users)
                .build();
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}/deactivate")
    public ResponseEntity<ApiResponse<Object>> deactivateUser(@PathVariable Long id) {
        userService.deactivateUser(id);
        ApiResponse<Object> response = ApiResponse.builder()
                .success(true)
                .message("User deactivated successfully")
                .data(null)
                .build();
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}/activate")
    public ResponseEntity<ApiResponse<Object>> activateUser(@PathVariable Long id) {
        userService.activateUser(id);
        ApiResponse<Object> response = ApiResponse.builder()
                .success(true)
                .message("User activated successfully")
                .data(null)
                .build();
        return ResponseEntity.ok(response);
    }

}