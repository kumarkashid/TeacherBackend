package upsc.upse.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import upsc.upse.dto.TeacherDashboardResponse;
import upsc.upse.entity.Teacher;
import upsc.upse.repository.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class TeacherDashboardService {

    private final ChapterRepository chapterRepository;
    private final CurriculumRepository curriculumRepository;
    private final AssignmentRepository assignmentRepository;
    private final CurriculumViewRepository curriculumViewRepository;

    public TeacherDashboardResponse getDashboard(Teacher teacher) {

        Long teacherId = teacher.getId();

        long totalClasses = teacher.getClasses().size();
        long totalSubjects = teacher.getSubjects().size();

        long totalChapters =
                chapterRepository.countByTeacherId(teacherId);

        long totalCurriculums =
                curriculumRepository.countByTeacherId(teacherId);

        long totalAssignments =
                assignmentRepository.countByTeacherId(teacherId);

        long totalViews =
                curriculumViewRepository
                        .countByCurriculumTeacherId(teacherId);

        // today uploads (curriculum created today)
        LocalDate today = LocalDate.now();
        LocalDateTime start = today.atStartOfDay();
        LocalDateTime end = today.atTime(23, 59, 59);

        long todayUploads =
                curriculumRepository
                        .countByTeacherIdAndCreatedAtBetween(
                                teacherId, start, end);

        // simple earning logic (example ₹50 per video)
        double earnings = totalCurriculums * 50.0;

        return TeacherDashboardResponse.builder()
                .teacherId(teacherId)
                .totalClasses(totalClasses)
                .totalSubjects(totalSubjects)
                .totalChapters(totalChapters)
                .totalCurriculums(totalCurriculums)
                .totalAssignments(totalAssignments)
                .totalViews(totalViews)
                .todayUploads(todayUploads)
                .estimatedEarnings(earnings)
                .build();
    }
}
