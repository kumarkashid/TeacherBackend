package upsc.upse.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import upsc.upse.dto.WatchHistoryResponse;
import upsc.upse.entity.*;
import upsc.upse.repository.*;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class WatchHistoryService {

    private final WatchHistoryRepository watchHistoryRepository;
    private final VideoRepository videoRepository;
    private final StudentRepository studentRepository;

    public void recordWatchHistory(Long studentId, Long videoId, Integer watchTime, Integer completionPercentage) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        Video video = videoRepository.findById(videoId)
                .orElseThrow(() -> new RuntimeException("Video not found"));

        WatchHistory history = WatchHistory.builder()
                .student(student)
                .video(video)
                .watchTime(watchTime)
                .completionPercentage(completionPercentage)
                .build();

        watchHistoryRepository.save(history);
    }

    public List<WatchHistoryResponse> getWatchHistoryByTeacher(Long teacherId) {
        return watchHistoryRepository.findByTeacherId(teacherId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public List<WatchHistoryResponse> getWatchHistoryByStudent(Long studentId) {
        return watchHistoryRepository.findByStudentId(studentId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    private WatchHistoryResponse mapToResponse(WatchHistory history) {
        return WatchHistoryResponse.builder()
                .id(history.getId())
                .studentId(history.getStudent().getId())
                .studentName(history.getStudent().getFirstName() + " " + history.getStudent().getLastName())
                .videoId(history.getVideo().getId())
                .videoTitle(history.getVideo().getTitle())
                .watchTime(history.getWatchTime())
                .completionPercentage(history.getCompletionPercentage())
                .watchedAt(history.getWatchedAt())
                .build();
    }
}
