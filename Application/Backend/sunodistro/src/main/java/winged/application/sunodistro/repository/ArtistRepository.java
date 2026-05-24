package winged.application.sunodistro.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import winged.application.sunodistro.entity.Artist;
import winged.application.sunodistro.entity.User;

import java.util.List;

public interface ArtistRepository extends JpaRepository<Artist, Long> {

    List<Artist> findByUser(User user);

}