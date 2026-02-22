package upsc.upse.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import upsc.upse.entity.ChapterCurriculum;

import java.util.List;

public interface ChapterCurriculumRepository
        extends JpaRepository<ChapterCurriculum, Long> {

    List<ChapterCurriculum> findByChapterId(Long chapterId);
}
