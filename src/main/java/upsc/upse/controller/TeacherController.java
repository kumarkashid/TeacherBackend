package upsc.upse.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import upsc.upse.dto.CreateChapterRequest;
import upsc.upse.dto.SelectClassRequest;
import upsc.upse.dto.SelectSubjectRequest;
import upsc.upse.entity.Chapter;
import upsc.upse.entity.ClassEntity;
import upsc.upse.entity.Subject;
import upsc.upse.entity.Teacher;
import upsc.upse.repository.ChapterRepository;
import upsc.upse.repository.ClassRepository;
import upsc.upse.repository.SubjectRepository;
import upsc.upse.repository.TeacherRepository;

import java.util.List;

@RestController
@RequestMapping("/api/teacher")
@RequiredArgsConstructor
public class TeacherController {

    private final TeacherRepository teacherRepository;
    private final ClassRepository classRepository;
    private final SubjectRepository subjectRepository;
    private final ChapterRepository chapterRepository;

    /* ================= SELECT CLASSES ================= */

    @PreAuthorize("hasRole('TEACHER')")
    @PostMapping("/select-classes")
    public ResponseEntity<String> selectClasses(
            @RequestBody @Valid SelectClassRequest request) {

        String email = SecurityContextHolder.getContext()
                .getAuthentication().getName();

        Teacher teacher = teacherRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Teacher not found"));

        List<ClassEntity> classes =
                classRepository.findAllById(request.getClassIds());

        teacher.setClasses(classes);
        teacherRepository.save(teacher);

        return ResponseEntity.ok("Classes selected successfully");
    }


    /* ================= SELECT SUBJECTS ================= */

@PreAuthorize("hasRole('TEACHER')")
@PostMapping("/select-subjects")
public ResponseEntity<String> selectSubjects(
        @RequestBody @Valid SelectSubjectRequest request) {

    String email = SecurityContextHolder.getContext()
            .getAuthentication().getName();

    Teacher teacher = teacherRepository.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("Teacher not found"));

    List<Subject> subjects =
            subjectRepository.findAllById(request.getSubjectIds());

    teacher.setSubjects(subjects);
    teacherRepository.save(teacher);

    return ResponseEntity.ok("Subjects selected successfully");
}

/* ================= CREATE CHAPTER ================= */

@PreAuthorize("hasRole('TEACHER')")
@PostMapping("/chapters")
public ResponseEntity<String> createChapter(
        @RequestBody @Valid CreateChapterRequest request) {

    String email = SecurityContextHolder.getContext()
            .getAuthentication().getName();

    Teacher teacher = teacherRepository.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("Teacher not found"));

    // 🔐 Check subject belongs to teacher
    boolean subjectAllowed = teacher.getSubjects()
            .stream()
            .anyMatch(s -> s.getId().equals(request.getSubjectId()));

    if (!subjectAllowed) {
        return ResponseEntity.badRequest()
                .body("You are not assigned to this subject");
    }

    Subject subject = subjectRepository.findById(request.getSubjectId())
            .orElseThrow(() -> new RuntimeException("Subject not found"));

    Chapter chapter = new Chapter();
    chapter.setTitle(request.getTitle());
    chapter.setDescription(request.getDescription());
    chapter.setSubject(subject);
    chapter.setTeacher(teacher);

    chapterRepository.save(chapter);

    return ResponseEntity.ok("Chapter created successfully");
}


}
