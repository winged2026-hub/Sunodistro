package winged.application.sunodistro.service;

import winged.application.sunodistro.dto.requests.CreateTicketRequest;
import winged.application.sunodistro.dto.requests.ReplyTicketRequest;
import winged.application.sunodistro.entity.SupportTicket;
import winged.application.sunodistro.entity.SupportTicketMessage;
import winged.application.sunodistro.enums.TicketStatus;

import java.util.List;

public interface SupportTicketService {

    SupportTicket createTicket(
            CreateTicketRequest request
    );

    SupportTicketMessage replyTicket(
            String ticketId,
            ReplyTicketRequest request
    );

    List<SupportTicket> getUserTickets(
            Long userId
    );

    List<SupportTicketMessage> getMessages(
            String ticketId
    );

    List<SupportTicket> getAllTickets();

    List<SupportTicket> getTicketsByStatus(
            TicketStatus status
    );

    SupportTicket assignTicket(
            String ticketId,
            Long adminId
    );

    SupportTicket updateTicketStatus(
            String ticketId,
            TicketStatus status
    );

    void deleteTicket(
            String ticketId
    );

    Long getOpenTicketCount();

    Long getResolvedTicketCount();

    Long getUrgentTicketCount();
}