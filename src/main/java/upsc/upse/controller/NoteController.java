package upsc.upse.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import upsc.upse.dto.NoteResponse;
import upsc.upse.dto.UploadNoteRequest;
import upsc.upse.service.NoteService;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/teacher/notes")
@RequiredArgsConstructor
public class NoteController {

    private final NoteService noteService;

    /* UPLOAD NOTE - Metadata only */
    @PostMapping
    public ResponseEntity<?> uploadNote(
            @RequestBody @Valid UploadNoteRequest request,
            Authentication auth) {

        String email = auth.getName();
        // For now, store file URL directly. File upload can be added later
        String fileUrl = "https://example.com/notes/" + System.currentTimeMillis();
        Long fileSize = 0L;
        
        Long id = noteService.uploadNote(request, email, fileUrl, fileSize);
        return ResponseEntity.ok("Note uploaded with id: " + id);
    }

    /* GET NOTES BY CHAPTER */
    @GetMapping("/chapter/{chapterId}")
    public ResponseEntity<List<NoteResponse>> getByChapter(@PathVariable Long chapterId) {
        return ResponseEntity.ok(noteService.getNotesByChapter(chapterId));
    }

    /* GET NOTES BY TEACHER */
    @GetMapping("/teacher/{teacherId}")
    public ResponseEntity<List<NoteResponse>> getByTeacher(@PathVariable Long teacherId) {
        return ResponseEntity.ok(noteService.getNotesByTeacher(teacherId));
    }
}
