package winged.application.sunodistro.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SubscriptionPlan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private Double price;
    private String billingType; // ONE_TIME / YEARLY
    private Integer maxArtists;
    private Integer maxReleases;
    private String description;
}