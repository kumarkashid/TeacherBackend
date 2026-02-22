package upsc.upse.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateAnnouncementRequest {
    
    @NotBlank
    private String title;
    
    @NotBlank
    private String message;
    
    @NotNull
    private Boolean isBroadcast; // true = all students, false = specific group
    
    private Long groupId; // required if isBroadcast is false
}
