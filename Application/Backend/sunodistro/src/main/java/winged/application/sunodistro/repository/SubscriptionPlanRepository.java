package winged.application.sunodistro.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import winged.application.sunodistro.entity.SubscriptionPlan;

public interface SubscriptionPlanRepository extends JpaRepository<SubscriptionPlan, Long> {
}