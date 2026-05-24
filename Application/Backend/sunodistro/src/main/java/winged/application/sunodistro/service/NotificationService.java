package winged.application.sunodistro.service;

import winged.application.sunodistro.entity.Notification;

import java.util.List;

public interface NotificationService {

    Notification createNotification(
            Long userId,
            String title,
            String message,
            String type
    );

    List<Notification> getUserNotifications(
            Long userId
    );
}