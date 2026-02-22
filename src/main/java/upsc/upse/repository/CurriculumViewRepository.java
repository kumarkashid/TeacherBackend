package upsc.upse.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import upsc.upse.entity.CurriculumView;

import java.util.List;

public interface CurriculumViewRepository
        extends JpaRepository<CurriculumView, Long> {

    List<CurriculumView> findByCurriculumId(Long curriculumId);
    
    long countByCurriculumTeacherId(Long teacherId);
}
