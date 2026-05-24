package winged.application.sunodistro.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Track {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String trackTitle;
    @Column(nullable = false)
    private boolean aiSong;
    @Column(nullable = false)
    private String audioFileUrl;
    private String version;
    @Column(nullable = false, unique = true)
    private String isrc; // ✅ correct place
    private Integer trackNumber; // ✅ VERY IMPORTANT
    private String lyrics; // ✅ moved from release
    @ManyToMany
    @JoinTable(name = "track_featuring")
    private List<Artist> featuring;
    @ManyToMany
    @JoinTable(name = "track_authors")
    private List<Artist> author;
    @ManyToMany
    @JoinTable(name = "track_composers")
    private List<Artist> composers;
    private String producer;
    private String publisher;
    @Column(nullable = false)
    private boolean explicitLyrics;
    @Column(nullable = false)
    private String genre;
    @Column(nullable = false)
    private String musicMood;
    @Column(nullable = false)
    private String language;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @ManyToOne
    @JoinColumn(name = "release_id")
    private Release release;

    @PrePersist
    public void onCreate() {
        createdAt = LocalDateTime.now();
    }

    @PreUpdate
    public void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}