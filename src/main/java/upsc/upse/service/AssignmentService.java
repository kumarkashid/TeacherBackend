package upsc.upse.service;

import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.stereotype.Service;
import upsc.upse.dto.CreateAssignmentRequest;
import upsc.upse.dto.UpdateAssignmentRequest;
import upsc.upse.entity.Assignment;
import upsc.upse.entity.AssignmentQuestion;
import upsc.upse.repository.AssignmentQuestionRepository;
import upsc.upse.repository.AssignmentRepository;

@Service
@RequiredArgsConstructor
public class AssignmentService {

    private final AssignmentRepository assignmentRepository;
    private final AssignmentQuestionRepository questionRepository;

    public Long createAssignment(CreateAssignmentRequest request, Long teacherId) {

        Assignment assignment = Assignment.builder()
                .classId(request.getClassId())
                .subjectId(request.getSubjectId())
                .chapterId(request.getChapterId())
                .title(request.getTitle())
                .description(request.getDescription())
                .totalMarks(request.getTotalMarks())
                .passingMarks(request.getPassingMarks())
                .dueDate(request.getDueDate())
                .teacherId(teacherId)
                .build();

        assignmentRepository.save(assignment);

        if (request.getQuestions() != null) {
            request.getQuestions().forEach(q -> {
                AssignmentQuestion question = AssignmentQuestion.builder()
                        .assignmentId(assignment.getId())
                        .questionText(q.getQuestionText())
                        .marks(q.getMarks())
                        .build();
                questionRepository.save(question);
            });
        }

        return assignment.getId();
    }

    public List<Assignment> getByChapter(Long chapterId) {
    return assignmentRepository.findByChapterId(chapterId);
}

public Assignment getById(Long id) {
    return assignmentRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Assignment not found"));
}


public Assignment update(Long id, UpdateAssignmentRequest req) {

    Assignment a = assignmentRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Assignment not found"));

    if (req.getTitle() != null) a.setTitle(req.getTitle());
    if (req.getDescription() != null) a.setDescription(req.getDescription());
    if (req.getTotalMarks() != null) a.setTotalMarks(req.getTotalMarks());
    if (req.getPassingMarks() != null) a.setPassingMarks(req.getPassingMarks());
    if (req.getDueDate() != null) a.setDueDate(req.getDueDate());

    return assignmentRepository.save(a);
}

public void delete(Long id) {
    if (!assignmentRepository.existsById(id)) {
        throw new RuntimeException("Assignment not found");
    }
    assignmentRepository.deleteById(id);
}
}
