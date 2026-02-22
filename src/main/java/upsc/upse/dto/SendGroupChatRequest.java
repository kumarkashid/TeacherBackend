package upsc.upse.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import upsc.upse.entity.SenderType;

@Data
public class SendGroupChatRequest {
    
    @NotNull
    private Long groupId;
    
    @NotBlank
    private String message;
}
