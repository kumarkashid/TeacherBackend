package upsc.upse.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import upsc.upse.dto.*;
import upsc.upse.entity.*;
import upsc.upse.repository.*;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StudentGroupService {

    private final StudentGroupRepository groupRepository;
    private final StudentRepository studentRepository;
    private final TeacherRepository teacherRepository;
    private final ClassRepository classRepository;
    private final SubjectRepository subjectRepository;

    public Long createGroup(CreateGroupRequest request, String teacherEmail) {
        Teacher teacher = teacherRepository.findByEmail(teacherEmail)
                .orElseThrow(() -> new RuntimeException("Teacher not found"));

        ClassEntity classEntity = classRepository.findById(request.getClassId())
                .orElseThrow(() -> new RuntimeException("Class not found"));

        Subject subject = null;
        if (request.getGroupType().name().equals("SUBJECT") && request.getSubjectId() != null) {
            subject = subjectRepository.findById(request.getSubjectId())
                    .orElseThrow(() -> new RuntimeException("Subject not found"));
        }

        List<Student> students = studentRepository.findAllById(request.getStudentIds());

        StudentGroup group = StudentGroup.builder()
                .name(request.getName())
                .description(request.getDescription())
                .groupType(request.getGroupType())
                .teacher(teacher)
                .classEntity(classEntity)
                .subject(subject)
                .students(students)
                .build();

        return groupRepository.save(group).getId();
    }

    public List<GroupResponse> getGroupsByTeacher(Long teacherId) {
        return groupRepository.findByTeacherId(teacherId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public GroupResponse getGroupById(Long groupId) {
        StudentGroup group = groupRepository.findById(groupId)
                .orElseThrow(() -> new RuntimeException("Group not found"));
        return mapToResponse(group);
    }

    private GroupResponse mapToResponse(StudentGroup group) {
        return GroupResponse.builder()
                .id(group.getId())
                .name(group.getName())
                .description(group.getDescription())
                .groupType(group.getGroupType())
                .classId(group.getClassEntity().getId())
                .className(group.getClassEntity().getName())
                .subjectId(group.getSubject() != null ? group.getSubject().getId() : null)
                .subjectName(group.getSubject() != null ? group.getSubject().getName() : null)
                .students(group.getStudents().stream()
                        .map(s -> StudentDTO.builder()
                                .id(s.getId())
                                .firstName(s.getFirstName())
                                .lastName(s.getLastName())
                                .email(s.getEmail())
                                .build())
                        .collect(Collectors.toList()))
                .createdAt(group.getCreatedAt())
                .build();
    }
}
