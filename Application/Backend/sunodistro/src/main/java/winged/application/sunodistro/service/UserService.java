package winged.application.sunodistro.service;

import org.springframework.web.multipart.MultipartFile;
import winged.application.sunodistro.dto.requests.RegisterRequest;
import winged.application.sunodistro.dto.response.UserResponse;
import winged.application.sunodistro.entity.User;
import winged.application.sunodistro.jwt.JwtRequest;
import winged.application.sunodistro.jwt.JwtResponse;

import java.util.List;

public interface UserService {

    UserResponse register(RegisterRequest request, MultipartFile image);
    JwtResponse login(JwtRequest request);
    UserResponse getUser(Long id);
    User getByEmail(String email);
    List<UserResponse> getAllUsers();
    UserResponse updateUser(Long id, RegisterRequest request, MultipartFile image);
    void deactivateUser(Long id);
    void activateUser(Long id);
}
