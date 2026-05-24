package winged.application.sunodistro.entity;

import jakarta.persistence.*;
import lombok.*;
import winged.application.sunodistro.enums.SenderType;

import java.time.LocalDateTime;

@Entity
@Table(name = "support_ticket_messages")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SupportTicketMessage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long ticketId;

    @Enumerated(EnumType.STRING)
    private SenderType senderType;

    private Long senderId;

    @Column(columnDefinition = "TEXT")
    private String message;

    private String attachmentUrl;

    private LocalDateTime createdAt;

    @PrePersist
    public void prePersist() {
        createdAt = LocalDateTime.now();
    }
}