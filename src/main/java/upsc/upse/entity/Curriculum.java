package upsc.upse.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Curriculum {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Column(length = 2000)
    private String description;

    private String videoUrl;

    private LocalDateTime createdAt;

    /* ================= RELATIONS ================= */

    @ManyToOne
    @JoinColumn(name = "chapter_id")
    private Chapter chapter;

    @ManyToOne
    @JoinColumn(name = "teacher_id")
    private Teacher teacher;

    /* ================= AUTO DATE ================= */

    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
    }
}
