package upsc.upse.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import upsc.upse.dto.CurriculumViewerDTO;
import upsc.upse.entity.ChapterCurriculum;
import upsc.upse.entity.CurriculumView;
import upsc.upse.repository.ChapterCurriculumRepository;
import upsc.upse.repository.CurriculumViewRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CurriculumViewService {

    private final CurriculumViewRepository viewRepo;
    private final ChapterCurriculumRepository curriculumRepo;

    // student watches video
    public void recordView(Long curriculumId,
                           Long studentId,
                           Integer progress) {

        ChapterCurriculum c = curriculumRepo.findById(curriculumId)
                .orElseThrow(() -> new RuntimeException("Curriculum not found"));

        CurriculumView v = CurriculumView.builder()
                .curriculum(c)
                .studentId(studentId)
                .progressPercent(progress)
                .viewedAt(LocalDateTime.now())
                .build();

        viewRepo.save(v);
    }

    // teacher viewers list
    public List<CurriculumViewerDTO> getViewers(Long curriculumId) {

    return viewRepo.findByCurriculumId(curriculumId)
            .stream()
            .map(v -> CurriculumViewerDTO.builder()
                    .studentId(v.getStudentId())
                    .progressPercent(v.getProgressPercent())
                    .viewedAt(v.getViewedAt())
                    .curriculumTitle(v.getCurriculum().getTitle())
                    .build())
            .toList();
}
}
