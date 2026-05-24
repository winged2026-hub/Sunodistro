package winged.application.sunodistro.entity;

import jakarta.persistence.*;
import lombok.*;
import winged.application.sunodistro.enums.ReleaseType;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "releases")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Release {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String artwork;
    @Column(nullable = false)
    private String releaseTitle;
    @Column(nullable = false, unique = true)
    private String upc; // ✅ FIXED (belongs here)
    @OneToMany(mappedBy = "release", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Track> tracks;
    @Column(nullable = false)
    private String label;
    @Column(nullable = false)
    private String cLine;
    @Column(nullable = false)
    private String pLine;
    @Column(nullable = false)
    private boolean parentalAdvisory;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ReleaseType releaseType;
    private LocalDate releaseDate;
    // ✅ MULTIPLE ARTISTS SUPPORT
    @ManyToMany
    @JoinTable(
            joinColumns = @JoinColumn(name = "release_id"),
            inverseJoinColumns = @JoinColumn(name = "artist_id")
    )
    private List<Artist> artists;

    private String status; // DRAFT / SUBMITTED / DISTRIBUTED
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;


    @PrePersist
    public void onCreate() {
        createdAt = LocalDateTime.now();
    }

    @PreUpdate
    public void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}

