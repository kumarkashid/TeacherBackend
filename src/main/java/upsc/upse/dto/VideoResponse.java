package upsc.upse.dto;

import lombok.Builder;
import lombok.Data;
import upsc.upse.entity.ContentType;

import java.time.LocalDateTime;

@Data
@Builder
public class VideoResponse {
    private Long id;
    private String title;
    private String description;
    private String videoUrl;
    private String thumbnailUrl;
    private Integer duration;
    private ContentType contentType;
    private Double price;
    private Long chapterId;
    private String chapterName;
    private LocalDateTime createdAt;
}
