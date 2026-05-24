package winged.application.sunodistro.serviceImpl;

import lombok.RequiredArgsConstructor;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;
import winged.application.sunodistro.dto.requests.CreateTicketRequest;
import winged.application.sunodistro.dto.requests.ReplyTicketRequest;
import winged.application.sunodistro.entity.SupportTicket;
import winged.application.sunodistro.entity.SupportTicketMessage;
import winged.application.sunodistro.enums.Priority;
import winged.application.sunodistro.enums.TicketStatus;
import winged.application.sunodistro.repository.SupportTicketMessageRepository;
import winged.application.sunodistro.repository.SupportTicketRepository;
import winged.application.sunodistro.service.NotificationService;
import winged.application.sunodistro.service.SupportTicketService;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class SupportTicketServiceImpl
        implements SupportTicketService {

    private final SupportTicketRepository ticketRepository;

    private final SupportTicketMessageRepository
            messageRepository;

    private final NotificationService
            notificationService;

    private final SimpMessagingTemplate
            messagingTemplate;

    @Override
    public SupportTicket createTicket(
            CreateTicketRequest request
    ) {

        SupportTicket ticket =
                SupportTicket.builder()
                        .ticketId(
                                "SUP-" +
                                        UUID.randomUUID()
                        )
                        .userId(request.getUserId())
                        .category(request.getCategory())
                        .subject(request.getSubject())
                        .description(request.getDescription())
                        .priority(request.getPriority())
                        .status(TicketStatus.OPEN)
                        .build();

        return ticketRepository.save(ticket);
    }

    @Override
    public SupportTicketMessage replyTicket(
            String ticketId,
            ReplyTicketRequest request
    ) {

        SupportTicket ticket =
                ticketRepository.findByTicketId(
                        ticketId
                ).orElseThrow();

        SupportTicketMessage message =
                SupportTicketMessage.builder()
                        .ticketId(ticket.getId())
                        .senderType(request.getSenderType())
                        .senderId(request.getSenderId())
                        .message(request.getMessage())
                        .attachmentUrl(
                                request.getAttachmentUrl()
                        )
                        .build();

        SupportTicketMessage saved =
                messageRepository.save(message);

        // LIVE CHAT MESSAGE
        messagingTemplate.convertAndSend(
                "/topic/tickets/" +
                        ticket.getUserId(),
                saved
        );

        // NOTIFICATION
        notificationService.createNotification(
                ticket.getUserId(),
                "New Ticket Reply",
                "You received a reply",
                "SUPPORT_REPLY"
        );

        return saved;
    }

    @Override
    public List<SupportTicket> getUserTickets(
            Long userId
    ) {

        return ticketRepository.findByUserId(
                userId
        );
    }

    @Override
    public List<SupportTicketMessage> getMessages(
            String ticketId
    )
    {

        SupportTicket ticket =
                ticketRepository.findByTicketId(
                        ticketId
                ).orElseThrow();

        return messageRepository.findByTicketId(
                ticket.getId()
        );
    }

    @Override
    public List<SupportTicket> getAllTickets() {

        return ticketRepository.findAll();
    }

    @Override
    public List<SupportTicket> getTicketsByStatus(
            TicketStatus status
    ) {

        return ticketRepository.findByStatus(
                status
        );
    }

    @Override
    public SupportTicket assignTicket(
            String ticketId,
            Long adminId
    ) {

        SupportTicket ticket =
                ticketRepository.findByTicketId(
                        ticketId
                ).orElseThrow();

        ticket.setAssignedTo(adminId);

        ticket.setStatus(
                TicketStatus.IN_REVIEW
        );

        SupportTicket updated =
                ticketRepository.save(ticket);

        notificationService.createNotification(
                ticket.getUserId(),
                "Ticket Assigned",
                "Your ticket is assigned to support team",
                "TICKET_ASSIGNED"
        );

        return updated;
    }

    @Override
    public SupportTicket updateTicketStatus(
            String ticketId,
            TicketStatus status
    ) {

        SupportTicket ticket =
                ticketRepository.findByTicketId(
                        ticketId
                ).orElseThrow();

        ticket.setStatus(status);

        SupportTicket updated =
                ticketRepository.save(ticket);

        // LIVE STATUS UPDATE
        messagingTemplate.convertAndSend(
                "/topic/ticket-status/" +
                        ticket.getUserId(),
                updated
        );

        notificationService.createNotification(
                ticket.getUserId(),
                "Ticket Status Updated",
                "Your ticket status changed to "
                        + status,
                "TICKET_STATUS"
        );

        return updated;
    }

    @Override
    public void deleteTicket(
            String ticketId
    ) {

        SupportTicket ticket =
                ticketRepository.findByTicketId(
                        ticketId
                ).orElseThrow();

        ticketRepository.delete(ticket);
    }

    @Override
    public Long getOpenTicketCount() {

        return ticketRepository.countByStatus(
                TicketStatus.OPEN
        );
    }

    @Override
    public Long getResolvedTicketCount() {

        return ticketRepository.countByStatus(
                TicketStatus.RESOLVED
        );
    }

    @Override
    public Long getUrgentTicketCount() {

        return ticketRepository.countByPriority(
                Priority.URGENT
        );
    }
}