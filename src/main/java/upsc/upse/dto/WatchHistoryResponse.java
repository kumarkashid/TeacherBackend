package upsc.upse.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class WatchHistoryResponse {
    private Long id;
    private Long studentId;
    private String studentName;
    private Long videoId;
    private String videoTitle;
    private Integer watchTime;
    private Integer completionPercentage;
    private LocalDateTime watchedAt;
}
