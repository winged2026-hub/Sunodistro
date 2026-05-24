package winged.application.sunodistro.mapper;


import winged.application.sunodistro.dto.response.UserResponse;
import winged.application.sunodistro.entity.User;

public class UserMapper {

    public static UserResponse toResponse(User user) {

        return UserResponse.builder()
                .id(user.getId())
                .imageUrl(user.getImageUrl())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .email(user.getEmail())
                .build();
    }
}