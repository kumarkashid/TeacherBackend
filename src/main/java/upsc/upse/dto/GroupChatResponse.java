package upsc.upse.dto;

import lombok.Builder;
import lombok.Data;
import upsc.upse.entity.SenderType;

import java.time.LocalDateTime;

@Data
@Builder
public class GroupChatResponse {
    private Long id;
    private Long groupId;
    private Long senderId;
    private String senderName;
    private SenderType senderType;
    private String message;
    private LocalDateTime sentAt;
}
