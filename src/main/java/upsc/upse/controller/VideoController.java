package upsc.upse.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import upsc.upse.dto.UploadVideoRequest;
import upsc.upse.dto.VideoResponse;
import upsc.upse.service.VideoService;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/teacher/videos")
@RequiredArgsConstructor
public class VideoController {

    private final VideoService videoService;

    /* UPLOAD VIDEO - Metadata only (actual file upload handled separately) */
    @PostMapping
    public ResponseEntity<?> uploadVideo(
            @RequestBody @Valid UploadVideoRequest request,
            Authentication auth) {

        String email = auth.getName();
        // For now, store video URL directly. File upload can be added later
        String videoUrl = "https://example.com/videos/" + System.currentTimeMillis();
        
        Long id = videoService.uploadVideo(request, email, videoUrl);
        return ResponseEntity.ok("Video uploaded with id: " + id);
    }

    /* GET VIDEOS BY CHAPTER */
    @GetMapping("/chapter/{chapterId}")
    public ResponseEntity<List<VideoResponse>> getByChapter(@PathVariable Long chapterId) {
        return ResponseEntity.ok(videoService.getVideosByChapter(chapterId));
    }

    /* GET VIDEOS BY TEACHER */
    @GetMapping("/teacher/{teacherId}")
    public ResponseEntity<List<VideoResponse>> getByTeacher(@PathVariable Long teacherId) {
        return ResponseEntity.ok(videoService.getVideosByTeacher(teacherId));
    }
}
