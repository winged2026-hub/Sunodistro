package winged.application.sunodistro.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import winged.application.sunodistro.service.NotificationService;

@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService
            notificationService;

    @GetMapping("/{userId}")
    public ResponseEntity<?> getNotifications(
            @PathVariable Long userId
    ) {

        return ResponseEntity.ok(
                notificationService
                        .getUserNotifications(userId)
        );
    }
}