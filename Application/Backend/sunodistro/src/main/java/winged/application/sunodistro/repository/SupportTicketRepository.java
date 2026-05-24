package winged.application.sunodistro.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import winged.application.sunodistro.entity.SupportTicket;
import winged.application.sunodistro.enums.Priority;
import winged.application.sunodistro.enums.TicketStatus;

import java.util.List;
import java.util.Optional;

public interface SupportTicketRepository
        extends JpaRepository<SupportTicket, Long> {

    Optional<SupportTicket> findByTicketId(
            String ticketId
    );

    List<SupportTicket> findByUserId(
            Long userId
    );

    List<SupportTicket> findByStatus(
            TicketStatus status
    );

    Long countByStatus(
            TicketStatus status
    );

    Long countByPriority(
            Priority priority
    );
}