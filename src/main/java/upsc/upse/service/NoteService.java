package upsc.upse.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import upsc.upse.dto.NoteResponse;
import upsc.upse.dto.UploadNoteRequest;
import upsc.upse.entity.*;
import upsc.upse.repository.*;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class NoteService {

    private final NoteRepository noteRepository;
    private final ChapterRepository chapterRepository;
    private final TeacherRepository teacherRepository;

    public Long uploadNote(UploadNoteRequest request, String teacherEmail, String fileUrl, Long fileSize) {
        Teacher teacher = teacherRepository.findByEmail(teacherEmail)
                .orElseThrow(() -> new RuntimeException("Teacher not found"));

        Chapter chapter = chapterRepository.findById(request.getChapterId())
                .orElseThrow(() -> new RuntimeException("Chapter not found"));

        // Verify chapter belongs to teacher's subject
        boolean subjectAllowed = teacher.getSubjects().stream()
                .anyMatch(s -> s.getId().equals(chapter.getSubject().getId()));

        if (!subjectAllowed) {
            throw new RuntimeException("You are not assigned to this subject");
        }

        Note note = Note.builder()
                .title(request.getTitle())
                .noteType(request.getNoteType())
                .fileUrl(fileUrl)
                .fileSize(fileSize)
                .contentType(request.getContentType())
                .price(request.getContentType() == ContentType.PAID ? request.getPrice() : 0.0)
                .chapter(chapter)
                .teacher(teacher)
                .build();

        return noteRepository.save(note).getId();
    }

    public List<NoteResponse> getNotesByChapter(Long chapterId) {
        return noteRepository.findByChapterId(chapterId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public List<NoteResponse> getNotesByTeacher(Long teacherId) {
        return noteRepository.findByTeacherId(teacherId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    private NoteResponse mapToResponse(Note note) {
        return NoteResponse.builder()
                .id(note.getId())
                .title(note.getTitle())
                .noteType(note.getNoteType())
                .fileUrl(note.getFileUrl())
                .fileSize(note.getFileSize())
                .contentType(note.getContentType())
                .price(note.getPrice())
                .chapterId(note.getChapter().getId())
                .chapterName(note.getChapter().getTitle())
                .createdAt(note.getCreatedAt())
                .build();
    }
}
