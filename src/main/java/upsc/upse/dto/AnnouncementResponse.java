package upsc.upse.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class AnnouncementResponse {
    private Long id;
    private String title;
    private String message;
    private Long teacherId;
    private String teacherName;
    private Long groupId;
    private String groupName;
    private Boolean isBroadcast;
    private LocalDateTime createdAt;
}
