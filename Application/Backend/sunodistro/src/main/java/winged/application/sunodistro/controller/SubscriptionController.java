package winged.application.sunodistro.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tools.jackson.databind.ObjectMapper;
import winged.application.sunodistro.dto.requests.ArtistRequest;
import winged.application.sunodistro.dto.response.ApiResponse;
import winged.application.sunodistro.dto.response.ArtistResponse;
import winged.application.sunodistro.entity.SubscriptionPlan;
import winged.application.sunodistro.entity.UserSubscription;
import winged.application.sunodistro.service.SubscriptionService;

import java.util.List;

@RestController
@RequestMapping("/api/subscriptions")
@RequiredArgsConstructor
public class SubscriptionController {

    private final SubscriptionService subscriptionService;
    @Autowired
    private ObjectMapper objectMapper;

    @PostMapping("/plans")
    public SubscriptionPlan createPlan(@RequestBody SubscriptionPlan request){
        return subscriptionService.createPlan(request);
    }

    @GetMapping("/plans")
    public ResponseEntity<ApiResponse<List<SubscriptionPlan>>> getPlans(){
        List<SubscriptionPlan> subscriptionPlansList = subscriptionService.getPlans();
        ApiResponse<List<SubscriptionPlan>> response = ApiResponse.<List<SubscriptionPlan>>builder()
                .success(true)
                .message("Plans Fetched successfully")
                .data(subscriptionPlansList)
                .build();
        return ResponseEntity.ok(response);
    }
    @PutMapping("/{planId}")
    public SubscriptionPlan updatePlan(
            @PathVariable Long planId,
            @RequestBody SubscriptionPlan request
    ) {
        return subscriptionService.updatePlan(planId, request);
    }



    @PostMapping("/subscribe")
    public UserSubscription subscribe(
            @RequestParam Long userId,
            @RequestParam Long planId
    ){
        return subscriptionService.subscribe(userId, planId);
    }

    @GetMapping("/user/{userId}")
    public UserSubscription getUserSubscription(@PathVariable Long userId){
        return subscriptionService.getUserSubscription(userId);
    }
}