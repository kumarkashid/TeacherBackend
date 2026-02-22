package upsc.upse.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class TeacherDashboardResponse {

    private Long teacherId;

    private long totalClasses;
    private long totalSubjects;
    private long totalChapters;
    private long totalCurriculums;
    private long totalAssignments;
    private long totalViews;

    private long todayUploads;
    private double estimatedEarnings;
}
