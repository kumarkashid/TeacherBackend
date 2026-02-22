package upsc.upse.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import upsc.upse.entity.CurriculumChat;

import java.util.List;

public interface CurriculumChatRepository
        extends JpaRepository<CurriculumChat, Long> {

    List<CurriculumChat> findByCurriculumIdOrderBySentAtAsc(Long curriculumId);
}
