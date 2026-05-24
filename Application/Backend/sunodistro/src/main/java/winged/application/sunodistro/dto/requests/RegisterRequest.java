package winged.application.sunodistro.dto.requests;

import lombok.Data;

@Data
public class RegisterRequest {
    private String imageUrl;
    private String firstName;
    private String lastName;
    private String email;
    private String password;
}