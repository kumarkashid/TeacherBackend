package upsc.upse.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class CurriculumChatDTO {

    private Long senderId;
    private String senderRole;
    private String message;
    private LocalDateTime sentAt;
}
