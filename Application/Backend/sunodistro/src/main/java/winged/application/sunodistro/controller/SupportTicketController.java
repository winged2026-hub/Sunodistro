package winged.application.sunodistro.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import winged.application.sunodistro.dto.requests.CreateTicketRequest;
import winged.application.sunodistro.dto.requests.ReplyTicketRequest;
import winged.application.sunodistro.service.SupportTicketService;

@RestController
@RequestMapping("/api/support")
@RequiredArgsConstructor
public class SupportTicketController {

    private final SupportTicketService
            supportTicketService;

    @PostMapping("/tickets")
    public ResponseEntity<?> createTicket(
            @RequestBody CreateTicketRequest request
    ) {

        return ResponseEntity.ok(
                supportTicketService.createTicket(
                        request
                )
        );
    }

    @PostMapping("/tickets/{ticketId}/reply")
    public ResponseEntity<?> replyTicket(
            @PathVariable String ticketId,
            @RequestBody ReplyTicketRequest request
    ) {

        return ResponseEntity.ok(
                supportTicketService.replyTicket(
                        ticketId,
                        request
                )
        );
    }

    @GetMapping("/tickets/user/{userId}")
    public ResponseEntity<?> getUserTickets(
            @PathVariable Long userId
    ) {

        return ResponseEntity.ok(
                supportTicketService.getUserTickets(
                        userId
                )
        );
    }

    @GetMapping("/tickets/{ticketId}/messages")
    public ResponseEntity<?> getMessages(
            @PathVariable String ticketId
    )
    {

        return ResponseEntity.ok(
                supportTicketService.getMessages(
                        ticketId
                )
        );
    }
}