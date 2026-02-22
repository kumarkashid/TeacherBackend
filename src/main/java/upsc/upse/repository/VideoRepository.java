package upsc.upse.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import upsc.upse.entity.Video;

import java.util.List;

@Repository
public interface VideoRepository extends JpaRepository<Video, Long> {
    List<Video> findByChapterId(Long chapterId);
    List<Video> findByTeacherId(Long teacherId);
}
