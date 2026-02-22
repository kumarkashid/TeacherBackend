package upsc.upse.dto;

import lombok.Data;

@Data
public class UpdateCurriculumRequest {

    private String title;
    private String description;
    private String videoUrl;
}
