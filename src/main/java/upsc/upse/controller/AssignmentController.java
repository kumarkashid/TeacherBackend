package upsc.upse.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import upsc.upse.dto.CreateAssignmentRequest;
import upsc.upse.dto.UpdateAssignmentRequest;
import upsc.upse.entity.Teacher;
import upsc.upse.repository.TeacherRepository;
import upsc.upse.service.AssignmentService;

@RestController
@RequestMapping("/api/teacher/assignments")
@RequiredArgsConstructor
public class AssignmentController {

    private final AssignmentService assignmentService;

    private final TeacherRepository teacherRepository ;

    @PostMapping
    public ResponseEntity<?> createAssignment(
            @RequestBody CreateAssignmentRequest request,
            Authentication authentication) {

        String email = authentication.getName();
        
        Teacher teacher = teacherRepository.findByEmail(email)
        .orElseThrow(() -> new RuntimeException("Teacher not found"));

        Long teacherId = teacher.getId();

        Long id = assignmentService.createAssignment(request, teacherId);

        return ResponseEntity.ok("Assignment created with id: " + id);
    }

    @GetMapping("/chapter/{chapterId}")
    public ResponseEntity<?> getByChapter(@PathVariable Long chapterId) {
    return ResponseEntity.ok(
            assignmentService.getByChapter(chapterId)
    );

     }


      @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
    return ResponseEntity.ok(
            assignmentService.getById(id)
    );
  }

  @PutMapping("/{id}")
public ResponseEntity<?> update(
        @PathVariable Long id,
        @RequestBody UpdateAssignmentRequest req) {

    return ResponseEntity.ok(
            assignmentService.update(id, req)
    );
}

@DeleteMapping("/{id}")
public ResponseEntity<?> delete(@PathVariable Long id) {
    assignmentService.delete(id);
    return ResponseEntity.ok("Assignment deleted");
}
}
