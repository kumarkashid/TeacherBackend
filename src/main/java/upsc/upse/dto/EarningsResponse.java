package upsc.upse.dto;

import lombok.Builder;
import lombok.Data;
import upsc.upse.entity.EarningType;

import java.time.LocalDateTime;

@Data
@Builder
public class EarningsResponse {
    private Long id;
    private EarningType earningType;
    private Long contentId;
    private String contentTitle;
    private Double amount;
    private String description;
    private LocalDateTime earnedAt;
}
