package upsc.upse.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class CurriculumViewerDTO {

    private Long studentId;
    private Integer progressPercent;
    private LocalDateTime viewedAt;
    private String curriculumTitle;
}
