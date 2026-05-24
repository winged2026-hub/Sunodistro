package winged.application.sunodistro.serviceImpl;

import lombok.RequiredArgsConstructor;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;
import winged.application.sunodistro.entity.Notification;
import winged.application.sunodistro.repository.NotificationRepository;
import winged.application.sunodistro.service.NotificationService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class NotificationServiceImpl
        implements NotificationService {

    private final NotificationRepository notificationRepository;

    private final SimpMessagingTemplate messagingTemplate;

    @Override
    public Notification createNotification(
            Long userId,
            String title,
            String message,
            String type
    ) {

        Notification notification =
                Notification.builder()
                        .userId(userId)
                        .title(title)
                        .message(message)
                        .type(type)
                        .isRead(false)
                        .build();

        Notification saved =
                notificationRepository.save(notification);

        // WEBSOCKET PUSH
        messagingTemplate.convertAndSend(
                "/topic/notifications/" + userId,
                saved
        );

        return saved;
    }

    @Override
    public List<Notification> getUserNotifications(
            Long userId
    ) {

        return notificationRepository
                .findByUserIdOrderByCreatedAtDesc(
                        userId
                );
    }
}