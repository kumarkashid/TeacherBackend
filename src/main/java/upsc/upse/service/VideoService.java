package upsc.upse.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import upsc.upse.dto.UploadVideoRequest;
import upsc.upse.dto.VideoResponse;
import upsc.upse.entity.*;
import upsc.upse.repository.*;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class VideoService {

    private final VideoRepository videoRepository;
    private final ChapterRepository chapterRepository;
    private final TeacherRepository teacherRepository;

    public Long uploadVideo(UploadVideoRequest request, String teacherEmail, String videoUrl) {
        Teacher teacher = teacherRepository.findByEmail(teacherEmail)
                .orElseThrow(() -> new RuntimeException("Teacher not found"));

        Chapter chapter = chapterRepository.findById(request.getChapterId())
                .orElseThrow(() -> new RuntimeException("Chapter not found"));

        // Verify chapter belongs to teacher's subject
        boolean subjectAllowed = teacher.getSubjects().stream()
                .anyMatch(s -> s.getId().equals(chapter.getSubject().getId()));

        if (!subjectAllowed) {
            throw new RuntimeException("You are not assigned to this subject");
        }

        Video video = Video.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .videoUrl(videoUrl)
                .duration(request.getDuration())
                .contentType(request.getContentType())
                .price(request.getContentType() == ContentType.PAID ? request.getPrice() : 0.0)
                .chapter(chapter)
                .teacher(teacher)
                .build();

        return videoRepository.save(video).getId();
    }

    public List<VideoResponse> getVideosByChapter(Long chapterId) {
        return videoRepository.findByChapterId(chapterId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public List<VideoResponse> getVideosByTeacher(Long teacherId) {
        return videoRepository.findByTeacherId(teacherId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    private VideoResponse mapToResponse(Video video) {
        return VideoResponse.builder()
                .id(video.getId())
                .title(video.getTitle())
                .description(video.getDescription())
                .videoUrl(video.getVideoUrl())
                .thumbnailUrl(video.getThumbnailUrl())
                .duration(video.getDuration())
                .contentType(video.getContentType())
                .price(video.getPrice())
                .chapterId(video.getChapter().getId())
                .chapterName(video.getChapter().getTitle())
                .createdAt(video.getCreatedAt())
                .build();
    }
}
