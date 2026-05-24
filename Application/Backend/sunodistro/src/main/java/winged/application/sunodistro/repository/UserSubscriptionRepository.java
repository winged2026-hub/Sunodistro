package winged.application.sunodistro.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import winged.application.sunodistro.entity.User;
import winged.application.sunodistro.entity.UserSubscription;

import java.util.Optional;

public interface UserSubscriptionRepository extends JpaRepository<UserSubscription, Long> {

    Optional<UserSubscription> findByUser(User user);

}