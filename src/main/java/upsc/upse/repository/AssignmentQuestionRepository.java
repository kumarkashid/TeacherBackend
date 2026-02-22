package upsc.upse.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import upsc.upse.entity.AssignmentQuestion;

import java.util.List;

public interface AssignmentQuestionRepository extends JpaRepository<AssignmentQuestion, Long> {

    List<AssignmentQuestion> findByAssignmentId(Long assignmentId);
}
