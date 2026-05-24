package winged.application.sunodistro.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import winged.application.sunodistro.entity.YoutubeClaimRelease;

import java.util.List;

@Repository
public interface YoutubeClaimReleaseRepository
        extends JpaRepository<YoutubeClaimRelease, Long> {
    List<YoutubeClaimRelease> findByUserId(Long userId);
}

