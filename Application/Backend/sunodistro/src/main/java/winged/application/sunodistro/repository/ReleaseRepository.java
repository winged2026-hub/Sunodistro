package winged.application.sunodistro.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import winged.application.sunodistro.entity.Artist;
import winged.application.sunodistro.entity.Release;
import winged.application.sunodistro.entity.User;

import java.util.List;

public interface ReleaseRepository extends JpaRepository<Release, Long> {

    List<Release> findByArtists(Artist artist);
    long countByArtists(Artist artist);
    List<Release> findByUserId(Long userId);
}