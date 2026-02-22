package upsc.upse.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import upsc.upse.entity.WatchHistory;

import java.util.List;

@Repository
public interface WatchHistoryRepository extends JpaRepository<WatchHistory, Long> {
    List<WatchHistory> findByStudentId(Long studentId);
    List<WatchHistory> findByVideoId(Long videoId);
    
    @Query("SELECT wh FROM WatchHistory wh JOIN wh.video v WHERE v.teacher.id = :teacherId")
    List<WatchHistory> findByTeacherId(Long teacherId);
}
