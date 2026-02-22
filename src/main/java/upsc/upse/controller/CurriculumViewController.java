package upsc.upse.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import upsc.upse.service.CurriculumViewService;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class CurriculumViewController {

    private final CurriculumViewService service;

    /* STUDENT WATCH EVENT */
    @PostMapping("/student/curriculum/{id}/view")
    public ResponseEntity<?> recordView(
            @PathVariable Long id,
            @RequestParam Long studentId,
            @RequestParam Integer progress) {

        service.recordView(id, studentId, progress);

        return ResponseEntity.ok("View recorded");
    }

    /* TEACHER VIEWERS LIST */
    @GetMapping("/teacher/curriculum/{id}/viewers")
    public ResponseEntity<?> viewers(@PathVariable Long id) {
        return ResponseEntity.ok(
                service.getViewers(id)
        );
    }
}
