package upsc.upse.dto;

import java.time.LocalDate;

import lombok.Data;


@Data
public class UpdateAssignmentRequest {

    private String title;
    private String description;
    private Integer totalMarks;
    private Integer passingMarks;
    private LocalDate dueDate;
}


