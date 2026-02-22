package upsc.upse.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import upsc.upse.dto.CreateGroupRequest;
import upsc.upse.dto.GroupResponse;
import upsc.upse.service.StudentGroupService;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/teacher/groups")
@RequiredArgsConstructor
public class StudentGroupController {

    private final StudentGroupService groupService;

    /* CREATE GROUP */
    @PostMapping
    public ResponseEntity<?> createGroup(
            @RequestBody @Valid CreateGroupRequest request,
            Authentication auth) {

        String email = auth.getName();
        Long id = groupService.createGroup(request, email);
        return ResponseEntity.ok("Group created with id: " + id);
    }

    /* GET GROUPS BY TEACHER */
    @GetMapping("/teacher/{teacherId}")
    public ResponseEntity<List<GroupResponse>> getByTeacher(@PathVariable Long teacherId) {
        return ResponseEntity.ok(groupService.getGroupsByTeacher(teacherId));
    }

    /* GET GROUP BY ID */
    @GetMapping("/{groupId}")
    public ResponseEntity<GroupResponse> getById(@PathVariable Long groupId) {
        return ResponseEntity.ok(groupService.getGroupById(groupId));
    }
}
