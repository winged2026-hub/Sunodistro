package winged.application.sunodistro.serviceImpl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import winged.application.sunodistro.entity.SubscriptionPlan;
import winged.application.sunodistro.entity.User;
import winged.application.sunodistro.entity.UserSubscription;
import winged.application.sunodistro.repository.SubscriptionPlanRepository;
import winged.application.sunodistro.repository.UserRepository;
import winged.application.sunodistro.repository.UserSubscriptionRepository;
import winged.application.sunodistro.service.SubscriptionService;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SubscriptionServiceImpl implements SubscriptionService {

    private final SubscriptionPlanRepository planRepository;
    private final UserSubscriptionRepository userSubscriptionRepository;
    private final UserRepository userRepository;

    @Override
    public SubscriptionPlan createPlan(SubscriptionPlan request) {

        SubscriptionPlan plan = SubscriptionPlan.builder()
                .name(request.getName())
                .price(request.getPrice())
                .billingType(request.getBillingType())
                .maxArtists(request.getMaxArtists())
                .maxReleases(request.getMaxReleases())
                .description(request.getDescription())
                .build();

        return planRepository.save(plan);
    }

    @Override
    public SubscriptionPlan updatePlan(Long planId, SubscriptionPlan request) {

        SubscriptionPlan plan = planRepository.findById(planId)
                .orElseThrow(() -> new RuntimeException("Subscription plan not found with id: " + planId));

        // Partial updates (only update provided fields)

        if (request.getName() != null && !request.getName().isBlank()) {
            plan.setName(request.getName());
        }

        if (request.getPrice() != null) {
            plan.setPrice(request.getPrice());
        }

        if (request.getBillingType() != null) {
            plan.setBillingType(request.getBillingType());
        }

        if (request.getMaxArtists() != null) {
            plan.setMaxArtists(request.getMaxArtists());
        }

        if (request.getMaxReleases() != null) {
            plan.setMaxReleases(request.getMaxReleases());
        }

        if (request.getDescription() != null && !request.getDescription().isBlank()) {
            plan.setDescription(request.getDescription());
        }

        return planRepository.save(plan);
    }

    @Override
    public List<SubscriptionPlan> getPlans() {
        return planRepository.findAll();
    }

    @Override
    public UserSubscription subscribe(Long userId, Long planId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        SubscriptionPlan plan = planRepository.findById(planId)
                .orElseThrow(() -> new RuntimeException("Plan not found"));

        UserSubscription subscription = UserSubscription.builder()
                .user(user)
                .plan(plan)
                .startDate(LocalDateTime.now())
                .endDate(LocalDateTime.now().plusYears(1))
                .status("ACTIVE")
                .build();

        return userSubscriptionRepository.save(subscription);
    }

    @Override
    public UserSubscription getUserSubscription(Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return userSubscriptionRepository.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Subscription not found"));
    }
}