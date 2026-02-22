package upsc.upse.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import upsc.upse.entity.Note;

import java.util.List;

@Repository
public interface NoteRepository extends JpaRepository<Note, Long> {
    List<Note> findByChapterId(Long chapterId);
    List<Note> findByTeacherId(Long teacherId);
}
