package winged.application.sunodistro.entity;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.*;
import lombok.*;
import winged.application.sunodistro.enums.Role;

import java.time.LocalDateTime;
import java.util.Date;

@Entity
@Table(name = "users")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String imageUrl;
    @JsonProperty("fName")
    @Column(name = "first_name", nullable = false)
    private String firstName;

    @JsonProperty("lName")
    @Column(name = "last_name", nullable = false)
    private String lastName;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    private Role role;

    private Boolean active;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

}
