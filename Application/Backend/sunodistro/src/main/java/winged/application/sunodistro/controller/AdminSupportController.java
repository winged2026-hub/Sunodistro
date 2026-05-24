package winged.application.sunodistro.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import winged.application.sunodistro.enums.TicketStatus;
import winged.application.sunodistro.service.SupportTicketService;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/admin/support")
@RequiredArgsConstructor
public class AdminSupportController {

    private final SupportTicketService
            supportTicketService;

    // ALL TICKETS
    @GetMapping("/tickets")
    public ResponseEntity<?> getAllTickets() {

        return ResponseEntity.ok(
                supportTicketService.getAllTickets()
        );
    }

    // FILTER BY STATUS
    @GetMapping("/tickets/status")
    public ResponseEntity<?> getTicketsByStatus(
            @RequestParam TicketStatus status
    ) {

        return ResponseEntity.ok(
                supportTicketService
                        .getTicketsByStatus(status)
        );
    }

    // ASSIGN TICKET
    @PatchMapping("/tickets/{ticketId}/assign")
    public ResponseEntity<?> assignTicket(
            @PathVariable String ticketId,
            @RequestParam Long adminId
    ) {

        return ResponseEntity.ok(
                supportTicketService.assignTicket(
                        ticketId,
                        adminId
                )
        );
    }

    // UPDATE STATUS
    @PatchMapping("/tickets/{ticketId}/status")
    public ResponseEntity<?> updateStatus(
            @PathVariable String ticketId,
            @RequestParam TicketStatus status
    ) {

        return ResponseEntity.ok(
                supportTicketService
                        .updateTicketStatus(
                                ticketId,
                                status
                        )
        );
    }

    // DELETE TICKET
    @DeleteMapping("/tickets/{ticketId}")
    public ResponseEntity<?> deleteTicket(
            @PathVariable String ticketId
    ) {

        supportTicketService.deleteTicket(
                ticketId
        );

        return ResponseEntity.ok(
                "Ticket deleted successfully"
        );
    }

    // DASHBOARD STATS
    @GetMapping("/dashboard")
    public ResponseEntity<?> dashboard() {

        Map<String, Object> response =
                new HashMap<>();

        response.put(
                "openTickets",
                supportTicketService
                        .getOpenTicketCount()
        );

        response.put(
                "resolvedTickets",
                supportTicketService
                        .getResolvedTicketCount()
        );

        response.put(
                "urgentTickets",
                supportTicketService
                        .getUrgentTicketCount()
        );

        return ResponseEntity.ok(response);
    }
}