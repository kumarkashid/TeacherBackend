package upsc.upse.dto;

import lombok.Data;

@Data
public class SendChatRequest {

    private Long curriculumId;
    private String message;
}
