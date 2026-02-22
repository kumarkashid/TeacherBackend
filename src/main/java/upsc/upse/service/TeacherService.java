package upsc.upse.service;


import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import upsc.upse.dto.TeacherRegisterRequest;
import upsc.upse.entity.ApprovalStatus;
import upsc.upse.entity.Role;
import upsc.upse.entity.Teacher;
import upsc.upse.repository.TeacherRepository;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class TeacherService {

    private final TeacherRepository teacherRepository;
    private final PasswordEncoder passwordEncoder;

    public void registerTeacher(TeacherRegisterRequest request) {

        if (teacherRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already registered");
        }

        Teacher teacher = new Teacher();

        teacher.setFirstName(request.getFirstName());
        teacher.setLastName(request.getLastName());
        teacher.setEmail(request.getEmail());
        teacher.setMobile(request.getMobile());
        teacher.setPassword(passwordEncoder.encode(request.getPassword()));

        teacher.setDistrict(request.getDistrict());
        teacher.setTaluka(request.getTaluka());
        teacher.setCity(request.getCity());
        teacher.setOrganization(request.getOrganization());

        teacher.setRole(Role.TEACHER);
        teacher.setStatus(ApprovalStatus.PENDING);
        teacher.setCreatedAt(LocalDateTime.now());

        teacherRepository.save(teacher);
    }
}
