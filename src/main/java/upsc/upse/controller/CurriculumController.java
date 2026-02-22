package upsc.upse.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import upsc.upse.dto.CreateCurriculumRequest;
import upsc.upse.dto.UpdateCurriculumRequest;
import upsc.upse.service.CurriculumService;

@RestController
@RequestMapping("/api/teacher/curriculum")
@RequiredArgsConstructor
public class CurriculumController {

    private final CurriculumService service;

    /* CREATE CURRICULUM */
    @PostMapping
    public ResponseEntity<?> create(
            @RequestBody CreateCurriculumRequest req,
            Authentication auth) {

        String email = auth.getName();

        Long id = service.create(req, email);

        return ResponseEntity.ok("Curriculum created id: " + id);
    }

    /* LIST BY CHAPTER */
    @GetMapping("/chapter/{chapterId}")
    public ResponseEntity<?> listByChapter(@PathVariable Long chapterId) {
        return ResponseEntity.ok(
                service.getByChapter(chapterId)
        );
    }


    //CONTROLLER UPDATE API UpdateCurriculum

    @PutMapping("/{id}")
public ResponseEntity<?> update(
        @PathVariable Long id,
        @RequestBody UpdateCurriculumRequest req,
        Authentication auth) {

    String email = auth.getName();

    return ResponseEntity.ok(
            service.update(id, req, email)
    );
}

//delete the curriculum 

@DeleteMapping("/{id}")
public ResponseEntity<?> delete(
        @PathVariable Long id,
        Authentication auth) {

    String email = auth.getName();

    service.delete(id, email);

    return ResponseEntity.ok("Curriculum deleted successfully");
}


}
