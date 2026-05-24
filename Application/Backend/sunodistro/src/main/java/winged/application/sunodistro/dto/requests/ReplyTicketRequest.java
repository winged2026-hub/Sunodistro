package winged.application.sunodistro.dto.requests;

import lombok.Data;
import winged.application.sunodistro.enums.SenderType;

@Data
public class ReplyTicketRequest {

    private SenderType senderType;
    private Long senderId;
    private String message;
    private String attachmentUrl;
}