package upsc.upse.dto;

import lombok.Builder;
import lombok.Data;
import upsc.upse.entity.ContentType;
import upsc.upse.entity.NoteType;

import java.time.LocalDateTime;

@Data
@Builder
public class NoteResponse {
    private Long id;
    private String title;
    private NoteType noteType;
    private String fileUrl;
    private Long fileSize;
    private ContentType contentType;
    private Double price;
    private Long chapterId;
    private String chapterName;
    private LocalDateTime createdAt;
}
