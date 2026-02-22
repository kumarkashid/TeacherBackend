package upsc.upse.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import upsc.upse.dto.SendChatRequest;
import upsc.upse.service.CurriculumChatService;

@RestController
@RequestMapping("/api/teacher/curriculum/chat")
@RequiredArgsConstructor
public class CurriculumChatController {

    private final CurriculumChatService service;

    /* SEND MESSAGE */
    @PostMapping
    public ResponseEntity<?> send(
            @RequestBody SendChatRequest req,
            Authentication auth) {

        String email = auth.getName();

        service.sendAsTeacher(email, req);

        return ResponseEntity.ok("Message sent");
    }

    /* GET CHAT */
    @GetMapping("/{curriculumId}")
    public ResponseEntity<?> list(@PathVariable Long curriculumId) {
        return ResponseEntity.ok(
                service.getChats(curriculumId)
        );
    }
}
