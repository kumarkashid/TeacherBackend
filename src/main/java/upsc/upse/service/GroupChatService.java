package upsc.upse.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import upsc.upse.dto.GroupChatResponse;
import upsc.upse.dto.SendGroupChatRequest;
import upsc.upse.entity.*;
import upsc.upse.repository.*;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class GroupChatService {

    private final GroupChatRepository groupChatRepository;
    private final StudentGroupRepository groupRepository;
    private final TeacherRepository teacherRepository;
    private final StudentRepository studentRepository;

    public Long sendMessageAsTeacher(SendGroupChatRequest request, String teacherEmail) {
        Teacher teacher = teacherRepository.findByEmail(teacherEmail)
                .orElseThrow(() -> new RuntimeException("Teacher not found"));

        StudentGroup group = groupRepository.findById(request.getGroupId())
                .orElseThrow(() -> new RuntimeException("Group not found"));

        GroupChat chat = GroupChat.builder()
                .group(group)
                .senderId(teacher.getId())
                .senderType(SenderType.TEACHER)
                .message(request.getMessage())
                .build();

        return groupChatRepository.save(chat).getId();
    }

    public Long sendMessageAsStudent(SendGroupChatRequest request, Long studentId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        StudentGroup group = groupRepository.findById(request.getGroupId())
                .orElseThrow(() -> new RuntimeException("Group not found"));

        // Verify student is in the group
        boolean isMember = group.getStudents().stream()
                .anyMatch(s -> s.getId().equals(studentId));

        if (!isMember) {
            throw new RuntimeException("You are not a member of this group");
        }

        GroupChat chat = GroupChat.builder()
                .group(group)
                .senderId(student.getId())
                .senderType(SenderType.STUDENT)
                .message(request.getMessage())
                .build();

        return groupChatRepository.save(chat).getId();
    }

    public List<GroupChatResponse> getChatMessages(Long groupId) {
        return groupChatRepository.findByGroupIdOrderBySentAtAsc(groupId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    private GroupChatResponse mapToResponse(GroupChat chat) {
        String senderName = "";
        if (chat.getSenderType() == SenderType.TEACHER) {
            senderName = teacherRepository.findById(chat.getSenderId())
                    .map(t -> t.getFirstName() + " " + t.getLastName())
                    .orElse("Unknown Teacher");
        } else {
            senderName = studentRepository.findById(chat.getSenderId())
                    .map(s -> s.getFirstName() + " " + s.getLastName())
                    .orElse("Unknown Student");
        }

        return GroupChatResponse.builder()
                .id(chat.getId())
                .groupId(chat.getGroup().getId())
                .senderId(chat.getSenderId())
                .senderName(senderName)
                .senderType(chat.getSenderType())
                .message(chat.getMessage())
                .sentAt(chat.getSentAt())
                .build();
    }
}
