package winged.application.sunodistro.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import winged.application.sunodistro.entity.Distribution;
import winged.application.sunodistro.entity.Release;

import java.util.List;

public interface DistributionRepository extends JpaRepository<Distribution, Long> {

    List<Distribution> findByRelease(Release release);

}