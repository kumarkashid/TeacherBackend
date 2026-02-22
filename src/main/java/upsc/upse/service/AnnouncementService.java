package upsc.upse.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import upsc.upse.dto.AnnouncementResponse;
import upsc.upse.dto.CreateAnnouncementRequest;
import upsc.upse.entity.*;
import upsc.upse.repository.*;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AnnouncementService {

    private final AnnouncementRepository announcementRepository;
    private final TeacherRepository teacherRepository;
    private final StudentGroupRepository groupRepository;

    public Long createAnnouncement(CreateAnnouncementRequest request, String teacherEmail) {
        Teacher teacher = teacherRepository.findByEmail(teacherEmail)
                .orElseThrow(() -> new RuntimeException("Teacher not found"));

        StudentGroup group = null;
        if (!request.getIsBroadcast() && request.getGroupId() != null) {
            group = groupRepository.findById(request.getGroupId())
                    .orElseThrow(() -> new RuntimeException("Group not found"));
        }

        Announcement announcement = Announcement.builder()
                .title(request.getTitle())
                .message(request.getMessage())
                .teacher(teacher)
                .group(group)
                .isBroadcast(request.getIsBroadcast())
                .build();

        return announcementRepository.save(announcement).getId();
    }

    public List<AnnouncementResponse> getAnnouncementsByTeacher(Long teacherId) {
        return announcementRepository.findByTeacherId(teacherId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public List<AnnouncementResponse> getBroadcastAnnouncements() {
        return announcementRepository.findByIsBroadcastTrue().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public List<AnnouncementResponse> getAnnouncementsByGroup(Long groupId) {
        return announcementRepository.findByGroupId(groupId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    private AnnouncementResponse mapToResponse(Announcement announcement) {
        return AnnouncementResponse.builder()
                .id(announcement.getId())
                .title(announcement.getTitle())
                .message(announcement.getMessage())
                .teacherId(announcement.getTeacher().getId())
                .teacherName(announcement.getTeacher().getFirstName() + " " + announcement.getTeacher().getLastName())
                .groupId(announcement.getGroup() != null ? announcement.getGroup().getId() : null)
                .groupName(announcement.getGroup() != null ? announcement.getGroup().getName() : null)
                .isBroadcast(announcement.getIsBroadcast())
                .createdAt(announcement.getCreatedAt())
                .build();
    }
}
