package upsc.upse.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import upsc.upse.dto.*;
import upsc.upse.entity.*;
import upsc.upse.repository.*;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CurriculumChatService {

    private final CurriculumChatRepository chatRepo;
    private final ChapterCurriculumRepository curriculumRepo;
    private final TeacherRepository teacherRepo;

    public void sendAsTeacher(String email, SendChatRequest req) {

        Teacher teacher = teacherRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Teacher not found"));

        ChapterCurriculum c = curriculumRepo.findById(req.getCurriculumId())
                .orElseThrow(() -> new RuntimeException("Curriculum not found"));

        CurriculumChat chat = CurriculumChat.builder()
                .curriculum(c)
                .senderId(teacher.getId())
                .senderRole("TEACHER")
                .message(req.getMessage())
                .sentAt(LocalDateTime.now())
                .build();

        chatRepo.save(chat);
    }

    public List<CurriculumChatDTO> getChats(Long curriculumId) {

        return chatRepo.findByCurriculumIdOrderBySentAtAsc(curriculumId)
                .stream()
                .map(c -> CurriculumChatDTO.builder()
                        .senderId(c.getSenderId())
                        .senderRole(c.getSenderRole())
                        .message(c.getMessage())
                        .sentAt(c.getSentAt())
                        .build())
                .toList();
    }
}
