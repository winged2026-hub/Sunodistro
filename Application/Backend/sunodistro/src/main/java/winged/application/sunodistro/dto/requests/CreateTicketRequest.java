package winged.application.sunodistro.dto.requests;

import lombok.Data;
import winged.application.sunodistro.enums.Priority;

@Data
public class CreateTicketRequest {

    private Long userId;
    private String category;
    private String subject;
    private String description;
    private Priority priority;
}
