package upsc.upse.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import upsc.upse.dto.EarningsResponse;
import upsc.upse.entity.*;
import upsc.upse.repository.*;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EarningsService {

    private final EarningRepository earningRepository;
    private final TeacherRepository teacherRepository;
    private final VideoRepository videoRepository;
    private final NoteRepository noteRepository;

    public void recordEarning(Long teacherId, EarningType earningType, Long contentId, Double amount, String description) {
        Teacher teacher = teacherRepository.findById(teacherId)
                .orElseThrow(() -> new RuntimeException("Teacher not found"));

        Earning earning = Earning.builder()
                .teacher(teacher)
                .earningType(earningType)
                .contentId(contentId)
                .amount(amount)
                .description(description)
                .build();

        earningRepository.save(earning);
    }

    public List<EarningsResponse> getEarningsByTeacher(Long teacherId) {
        return earningRepository.findByTeacherId(teacherId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public Double getTotalEarnings(Long teacherId) {
        return earningRepository.findByTeacherId(teacherId).stream()
                .mapToDouble(Earning::getAmount)
                .sum();
    }

    private EarningsResponse mapToResponse(Earning earning) {
        String contentTitle = "";
        if (earning.getEarningType() == EarningType.VIDEO) {
            contentTitle = videoRepository.findById(earning.getContentId())
                    .map(Video::getTitle)
                    .orElse("Unknown Video");
        } else {
            contentTitle = noteRepository.findById(earning.getContentId())
                    .map(Note::getTitle)
                    .orElse("Unknown Note");
        }

        return EarningsResponse.builder()
                .id(earning.getId())
                .earningType(earning.getEarningType())
                .contentId(earning.getContentId())
                .contentTitle(contentTitle)
                .amount(earning.getAmount())
                .description(earning.getDescription())
                .earnedAt(earning.getEarnedAt())
                .build();
    }
}
