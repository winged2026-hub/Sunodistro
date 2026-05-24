package winged.application.sunodistro.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import winged.application.sunodistro.enums.OacStatus;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "oac_requests")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class OacRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long userId;
    private Long artistId;
    private String email;
    private String phoneNumber;
    // CHANNELS + LINKS
    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "oac_request_id")
    private List<Link> links = new ArrayList<>();
    private String instagramUrl;
    private String facebookUrl;
    private String websiteUrl;

    // DISTRIBUTION
    private String distributorName;
    private String labelName;
    private String upc;
    private String isrc;
    // STATUS
    @Enumerated(EnumType.STRING)
    private OacStatus status;

    // YOUTUBE RESPONSE
    @Column(length = 1000)
    private String officialArtistChannelUrl;
    private String officialArtistChannelId;
    @Column(columnDefinition = "TEXT")
    private String youtubeResponse;

    // FILES
    private String artistImageUrl;
    private String identityProofUrl;

    // TERMS
    private Boolean acceptedTerms = false;
    // TIMESTAMPS
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}