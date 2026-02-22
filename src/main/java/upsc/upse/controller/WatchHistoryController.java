package upsc.upse.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import upsc.upse.dto.WatchHistoryResponse;
import upsc.upse.service.WatchHistoryService;

import java.util.List;

@RestController
@RequestMapping("/api/teacher/watch-history")
@RequiredArgsConstructor
public class WatchHistoryController {

    private final WatchHistoryService watchHistoryService;

    /* GET WATCH HISTORY BY TEACHER */
    @GetMapping("/teacher/{teacherId}")
    public ResponseEntity<List<WatchHistoryResponse>> getByTeacher(@PathVariable Long teacherId) {
        return ResponseEntity.ok(watchHistoryService.getWatchHistoryByTeacher(teacherId));
    }

    /* GET WATCH HISTORY BY STUDENT */
    @GetMapping("/student/{studentId}")
    public ResponseEntity<List<WatchHistoryResponse>> getByStudent(@PathVariable Long studentId) {
        return ResponseEntity.ok(watchHistoryService.getWatchHistoryByStudent(studentId));
    }
}
