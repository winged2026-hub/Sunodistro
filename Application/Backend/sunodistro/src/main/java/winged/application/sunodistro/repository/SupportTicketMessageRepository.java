package winged.application.sunodistro.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import winged.application.sunodistro.entity.SupportTicketMessage;

import java.util.List;

public interface SupportTicketMessageRepository
        extends JpaRepository<SupportTicketMessage, Long> {

    List<SupportTicketMessage> findByTicketId(
            Long ticketId
    );
}