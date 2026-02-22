package upsc.upse.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "watch_history")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WatchHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "student_id")
    private Student student;

    @ManyToOne
    @JoinColumn(name = "video_id")
    private Video video;

    private Integer watchTime; // in seconds

    private Integer completionPercentage;

    private LocalDateTime watchedAt;

    @PrePersist
    public void prePersist() {
        this.watchedAt = LocalDateTime.now();
    }
}
