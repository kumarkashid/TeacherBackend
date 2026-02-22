package upsc.upse.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import upsc.upse.dto.GroupChatResponse;
import upsc.upse.dto.SendGroupChatRequest;
import upsc.upse.service.GroupChatService;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/teacher/group-chat")
@RequiredArgsConstructor
public class GroupChatController {

    private final GroupChatService groupChatService;

    /* SEND MESSAGE AS TEACHER */
    @PostMapping
    public ResponseEntity<?> sendMessage(
            @RequestBody @Valid SendGroupChatRequest request,
            Authentication auth) {

        String email = auth.getName();
        Long id = groupChatService.sendMessageAsTeacher(request, email);
        return ResponseEntity.ok("Message sent with id: " + id);
    }

    /* GET CHAT MESSAGES BY GROUP */
    @GetMapping("/{groupId}")
    public ResponseEntity<List<GroupChatResponse>> getMessages(@PathVariable Long groupId) {
        return ResponseEntity.ok(groupChatService.getChatMessages(groupId));
    }
}
