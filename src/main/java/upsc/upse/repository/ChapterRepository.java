package upsc.upse.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import upsc.upse.entity.Chapter;

import java.util.List;

public interface ChapterRepository extends JpaRepository<Chapter, Long> {

    List<Chapter> findByTeacherId(Long teacherId);

    List<Chapter> findBySubjectId(Long subjectId);

    long countByTeacherId(Long teacherId);
}
