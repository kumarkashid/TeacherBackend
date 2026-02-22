package upsc.upse.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import upsc.upse.dto.AnnouncementResponse;
import upsc.upse.dto.CreateAnnouncementRequest;
import upsc.upse.service.AnnouncementService;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/teacher/announcements")
@RequiredArgsConstructor
public class AnnouncementController {

    private final AnnouncementService announcementService;

    /* CREATE ANNOUNCEMENT (Group or Broadcast) */
    @PostMapping
    public ResponseEntity<?> createAnnouncement(
            @RequestBody @Valid CreateAnnouncementRequest request,
            Authentication auth) {

        String email = auth.getName();
        Long id = announcementService.createAnnouncement(request, email);
        return ResponseEntity.ok("Announcement created with id: " + id);
    }

    /* GET ANNOUNCEMENTS BY TEACHER */
    @GetMapping("/teacher/{teacherId}")
    public ResponseEntity<List<AnnouncementResponse>> getByTeacher(@PathVariable Long teacherId) {
        return ResponseEntity.ok(announcementService.getAnnouncementsByTeacher(teacherId));
    }

    /* GET BROADCAST ANNOUNCEMENTS */
    @GetMapping("/broadcast")
    public ResponseEntity<List<AnnouncementResponse>> getBroadcasts() {
        return ResponseEntity.ok(announcementService.getBroadcastAnnouncements());
    }

    /* GET ANNOUNCEMENTS BY GROUP */
    @GetMapping("/group/{groupId}")
    public ResponseEntity<List<AnnouncementResponse>> getByGroup(@PathVariable Long groupId) {
        return ResponseEntity.ok(announcementService.getAnnouncementsByGroup(groupId));
    }
}
