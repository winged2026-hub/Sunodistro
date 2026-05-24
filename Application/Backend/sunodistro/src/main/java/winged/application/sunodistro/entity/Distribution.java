package winged.application.sunodistro.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Distribution {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String platform;

    private String status; // PENDING / SENT / LIVE / FAILED

    private LocalDateTime submittedAt;

    @ManyToOne
    @JoinColumn(name = "release_id")
    private Release release;
}