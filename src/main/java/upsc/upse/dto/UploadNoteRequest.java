package upsc.upse.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import upsc.upse.entity.ContentType;
import upsc.upse.entity.NoteType;

@Data
public class UploadNoteRequest {
    
    @NotBlank
    private String title;
    
    @NotNull
    private NoteType noteType; // PDF or PPT
    
    @NotNull
    private Long chapterId;
    
    @NotNull
    private ContentType contentType; // FREE or PAID
    
    private Double price; // required if contentType is PAID
}
