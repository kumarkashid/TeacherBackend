package upsc.upse.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import upsc.upse.entity.Announcement;

import java.util.List;

@Repository
public interface AnnouncementRepository extends JpaRepository<Announcement, Long> {
    List<Announcement> findByTeacherId(Long teacherId);
    List<Announcement> findByGroupId(Long groupId);
    List<Announcement> findByIsBroadcastTrue();
}
