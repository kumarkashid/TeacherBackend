package upsc.upse.dto;

import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
public class CreateAssignmentRequest {

    private Long classId;
    private Long subjectId;
    private Long chapterId;

    private String title;
    private String description;

    private Integer totalMarks;
    private Integer passingMarks;

    private LocalDate dueDate;

    private List<QuestionDTO> questions;

    @Data
    public static class QuestionDTO {
        private String questionText;
        private Integer marks;
    }
}
