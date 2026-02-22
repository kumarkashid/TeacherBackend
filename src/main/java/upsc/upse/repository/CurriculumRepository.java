package upsc.upse.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import upsc.upse.entity.Curriculum;

import java.time.LocalDateTime;

public interface CurriculumRepository extends JpaRepository<Curriculum, Long> {

    long countByTeacherId(Long teacherId);

    long countByTeacherIdAndCreatedAtBetween(
            Long teacherId,
            LocalDateTime start,
            LocalDateTime end
    );
}
