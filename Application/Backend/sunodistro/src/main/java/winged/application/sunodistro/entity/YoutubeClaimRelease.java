package winged.application.sunodistro.entity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import winged.application.sunodistro.enums.ClaimReleaseStatus;
import java.time.LocalDateTime;

@Entity
@Table(name = "youtube_claim_releases")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class YoutubeClaimRelease {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // USER
    private Long userId;

    // ARTIST
    private Long artistId;
    private String artistName;

    // RELEASE DETAILS
    private String releaseTitle;
    private String songTitle;

    // YOUTUBE
    private String youtubeVideoUrl;
    private String youtubeChannelUrl;

    // DISTRIBUTION
    private String distributorName;
    private String labelName;

    // TRACK DETAILS
    private String upc;
    private String isrc;

    // CONTACT
    private String email;
    private String phoneNumber;

    // STATUS
    @Enumerated(EnumType.STRING)
    private ClaimReleaseStatus status;

    // ADMIN RESPONSE
    @Column(columnDefinition = "TEXT")
    private String adminResponse;

    // FILES
    private String copyrightProofUrl;
    private String identityProofUrl;

    // TERMS
    private Boolean acceptedTerms = false;

    // TIMESTAMPS
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @PrePersist
    public void onCreate() {
    }
}
