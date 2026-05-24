package winged.application.sunodistro.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import winged.application.sunodistro.entity.Notification;

import java.util.List;

public interface NotificationRepository
        extends JpaRepository<Notification, Long> {

    List<Notification> findByUserIdOrderByCreatedAtDesc(
            Long userId
    );
}
