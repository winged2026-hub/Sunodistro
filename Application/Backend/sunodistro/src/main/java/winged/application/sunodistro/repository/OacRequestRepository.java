package winged.application.sunodistro.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import winged.application.sunodistro.entity.OacRequest;

import java.util.List;

@Repository
public interface OacRequestRepository extends JpaRepository<OacRequest, Long> {

    List<OacRequest> findByUserId(Long userId);

    List<OacRequest> findByArtistId(Long artistId);
}