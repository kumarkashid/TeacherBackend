package upsc.upse.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Assignment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long classId;
    private Long subjectId;
    private Long chapterId;

    private String title;

    @Column(length = 2000)
    private String description;

    private Integer totalMarks;
    private Integer passingMarks;

    private LocalDate dueDate;

    private Long teacherId;

    @ManyToOne
@JoinColumn(name = "curriculum_id")
private Curriculum curriculum;
}
