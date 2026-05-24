package winged.application.sunodistro.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import winged.application.sunodistro.entity.Release;
import winged.application.sunodistro.entity.Track;

import java.util.List;

public interface TrackRepository extends JpaRepository<Track, Long> {

    List<Track> findByRelease(Release release);

}