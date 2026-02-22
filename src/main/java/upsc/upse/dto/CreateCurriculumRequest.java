package upsc.upse.dto;

import lombok.Data;

@Data
public class CreateCurriculumRequest {

    private Long chapterId;
    private String title;
    private String description;
    private String videoUrl;
}
