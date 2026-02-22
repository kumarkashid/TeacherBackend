package upsc.upse.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "curriculum_chat")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CurriculumChat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "curriculum_id")
    private ChapterCurriculum curriculum;

    private Long senderId;

    private String senderRole; // TEACHER / STUDENT

    @Column(length = 2000)
    private String message;

    private LocalDateTime sentAt;
}
