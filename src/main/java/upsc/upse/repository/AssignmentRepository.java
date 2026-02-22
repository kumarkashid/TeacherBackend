package upsc.upse.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import upsc.upse.entity.Assignment;

import java.util.List;

public interface AssignmentRepository extends JpaRepository<Assignment, Long> {

    List<Assignment> findByChapterId(Long chapterId);

    List<Assignment> findByTeacherId(Long teacherId);
    
    long countByTeacherId(Long teacherId);
}
