package winged.application.sunodistro.service;

import winged.application.sunodistro.entity.SubscriptionPlan;
import winged.application.sunodistro.entity.UserSubscription;

import java.util.List;

public interface SubscriptionService {

    SubscriptionPlan createPlan(SubscriptionPlan request);
    SubscriptionPlan updatePlan(Long planId, SubscriptionPlan request);
    List<SubscriptionPlan> getPlans();

    UserSubscription subscribe(Long userId, Long planId);

    UserSubscription getUserSubscription(Long userId);

}
