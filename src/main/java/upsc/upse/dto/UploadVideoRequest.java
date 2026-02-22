package upsc.upse.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import upsc.upse.entity.ContentType;

@Data
public class UploadVideoRequest {
    
    @NotBlank
    private String title;
    
    private String description;
    
    @NotNull
    private Long chapterId;
    
    @NotNull
    private ContentType contentType; // FREE or PAID
    
    private Double price; // required if contentType is PAID
    
    private Integer duration; // in seconds
}
