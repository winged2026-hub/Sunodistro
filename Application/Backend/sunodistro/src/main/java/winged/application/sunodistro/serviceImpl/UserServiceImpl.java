package winged.application.sunodistro.serviceImpl;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import winged.application.sunodistro.config.FileUploadUtil;
import winged.application.sunodistro.dto.requests.RegisterRequest;
import winged.application.sunodistro.dto.response.UserResponse;
import winged.application.sunodistro.entity.User;
import winged.application.sunodistro.enums.Role;
import winged.application.sunodistro.jwt.JwtHelper;
import winged.application.sunodistro.jwt.JwtRequest;
import winged.application.sunodistro.jwt.JwtResponse;
import winged.application.sunodistro.mapper.UserMapper;
import winged.application.sunodistro.repository.UserRepository;
import winged.application.sunodistro.service.UserService;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtHelper jwtHelper;

    @Override
    public UserResponse register(RegisterRequest request, MultipartFile image) {

        if(userRepository.existsByEmail(request.getEmail())){
            throw new RuntimeException("Email already exists");
        }

        String imagePath = null;

        if (image != null && !image.isEmpty()) {
            imagePath = FileUploadUtil.saveFile(image);
        }
        User user = User.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .imageUrl(imagePath)
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(Role.USER)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .active(true)
                .build();

        userRepository.save(user);

        return UserMapper.toResponse(user);
    }

    @Override
    public JwtResponse login(JwtRequest request) {

        // 1. Fetch user by email
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        // 2. Check if user is active
//        if (!user.isActive()) {
//            throw new RuntimeException("User account is deactivated");
//        }

        // 3. Validate password
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        // 4. Generate JWT token
        String token = jwtHelper.generateToken(user.getEmail());

        // 5. Return response
        return JwtResponse.builder()
                .jwtToken(token)
                .userId(user.getId())
                .build();
    }

    @Override
    public UserResponse getUser(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return UserMapper.toResponse(user);
    }

    @Override
    public User getByEmail(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return user;
    }

    @Override
    public UserResponse updateUser(Long id, RegisterRequest request, MultipartFile image) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        // ✅ Update only if present
        if (request.getFirstName() != null && !request.getFirstName().isBlank()) {
            user.setFirstName(request.getFirstName());
        }
        if (request.getLastName() != null && !request.getLastName().isBlank()) {
            user.setLastName(request.getLastName());
        }
        if (request.getEmail() != null && !request.getEmail().isBlank()) {
            if (!user.getEmail().equals(request.getEmail())
                    && userRepository.existsByEmail(request.getEmail())) {
                throw new RuntimeException("Email already exists");
            }
            user.setEmail(request.getEmail());
        }
        if (request.getPassword() != null && !request.getPassword().isBlank()) {
            user.setPassword(passwordEncoder.encode(request.getPassword()));
        }
        // ✅ Image update (optional)
        if (image != null && !image.isEmpty()) {
            String imagePath = FileUploadUtil.saveFile(image);
            user.setImageUrl(imagePath);
        }
        user.setUpdatedAt(LocalDateTime.now());
        userRepository.save(user);
        return UserMapper.toResponse(user);
    }

    @Override
    public List<UserResponse> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(UserMapper::toResponse)
                .toList();
    }


    @Override
    public void deactivateUser(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        user.setActive(false);
        user.setUpdatedAt(LocalDateTime.now());
        userRepository.save(user);
    }

    @Override
    public void activateUser(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        user.setActive(true);
        user.setUpdatedAt(LocalDateTime.now());
        userRepository.save(user);
    }

}
