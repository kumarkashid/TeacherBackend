package upsc.upse.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import upsc.upse.dto.CreateCurriculumRequest;
import upsc.upse.dto.UpdateCurriculumRequest;
import upsc.upse.entity.*;
import upsc.upse.repository.*;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CurriculumService {

    private final ChapterCurriculumRepository curriculumRepo;
    private final ChapterRepository chapterRepo;
    private final TeacherRepository teacherRepo;

    public Long create(CreateCurriculumRequest req, String email) {

        Teacher teacher = teacherRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Teacher not found"));

        Chapter chapter = chapterRepo.findById(req.getChapterId())
                .orElseThrow(() -> new RuntimeException("Chapter not found"));

        ChapterCurriculum c = ChapterCurriculum.builder()
                .title(req.getTitle())
                .description(req.getDescription())
                .videoUrl(req.getVideoUrl())
                .chapter(chapter)
                .teacher(teacher)
                .createdAt(LocalDateTime.now())
                .build();

        curriculumRepo.save(c);

        return c.getId();
    }

    public List<ChapterCurriculum> getByChapter(Long chapterId) {
        return curriculumRepo.findByChapterId(chapterId);
    }

    public ChapterCurriculum update(
        Long id,
        UpdateCurriculumRequest req,
        String email) {

    ChapterCurriculum c = curriculumRepo.findById(id)
            .orElseThrow(() -> new RuntimeException("Curriculum not found"));

    // 🔐 ensure only owner teacher can update
    if (!c.getTeacher().getEmail().equals(email)) {
        throw new RuntimeException("You cannot update this curriculum");
    }

    if (req.getTitle() != null)
        c.setTitle(req.getTitle());

    if (req.getDescription() != null)
        c.setDescription(req.getDescription());

    if (req.getVideoUrl() != null)
        c.setVideoUrl(req.getVideoUrl());

    return curriculumRepo.save(c);
}

public void delete(Long id, String email) {

    ChapterCurriculum c = curriculumRepo.findById(id)
            .orElseThrow(() -> new RuntimeException("Curriculum not found"));

    // 🔐 ensure only owner teacher can delete
    if (!c.getTeacher().getEmail().equals(email)) {
        throw new RuntimeException("You cannot delete this curriculum");
    }

    curriculumRepo.delete(c);
}


}
