package upsc.upse.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import upsc.upse.dto.AdminRegisterRequest;
import upsc.upse.dto.CreateClassRequest;
import upsc.upse.dto.CreateSubjectRequest;
import upsc.upse.dto.LoginRequest;
import upsc.upse.entity.Admin;
import upsc.upse.entity.ApprovalStatus;
import upsc.upse.entity.ClassEntity;
import upsc.upse.entity.Subject;
import upsc.upse.entity.Teacher;
import upsc.upse.repository.AdminRepository;
import upsc.upse.repository.ClassRepository;
import upsc.upse.repository.SubjectRepository;
import upsc.upse.repository.TeacherRepository;
import upsc.upse.security.JwtUtil;
import upsc.upse.service.AdminService;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {

    private final AdminRepository adminRepository;
    private final AdminService adminService;
    private final TeacherRepository teacherRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final ClassRepository classRepository;
    private final SubjectRepository subjectRepository;

    /* ================= ADMIN REGISTER ================= */

    @PostMapping("/register")
    public ResponseEntity<String> registerAdmin(
            @RequestBody @Valid AdminRegisterRequest request) {

        adminService.registerAdmin(request);
        return ResponseEntity.ok("Admin registered successfully");
    }

    /* ================= ADMIN LOGIN ================= */

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {

        Admin admin = adminRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Invalid credentials"));

        if (!passwordEncoder.matches(
                request.getPassword(), admin.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        String token = jwtUtil.generateToken(
                admin.getEmail(),
                admin.getRole().name()
        );

        return ResponseEntity.ok(Map.of(
                "token", token,
                "role", admin.getRole()
        ));
    }

    /* ================= APPROVE TEACHER ================= */

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/teacher/{id}/approve")
    public ResponseEntity<String> approveTeacher(@PathVariable Long id) {

        Teacher teacher = teacherRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Teacher not found"));

        teacher.setStatus(ApprovalStatus.APPROVED);
        teacherRepository.save(teacher);

        return ResponseEntity.ok("Teacher approved successfully");
    }

    /* ================= PENDING TEACHERS ================= */

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/teachers/pending")
    public List<Teacher> pendingTeachers() {
        return teacherRepository.findByStatus(ApprovalStatus.PENDING);
    }


    // for the adding the class

    @PreAuthorize("hasRole('ADMIN')")
@PostMapping("/classes")
public ResponseEntity<String> createClass(
        @RequestBody @Valid CreateClassRequest request) {

    if (classRepository.existsByName(request.getName())) {
        return ResponseEntity.badRequest().body("Class already exists");
    }

    ClassEntity classEntity = new ClassEntity();
    classEntity.setName(request.getName());
    classEntity.setStream(request.getStream());
    classEntity.setImage(request.getImage());

    classRepository.save(classEntity);

    return ResponseEntity.ok("Class created successfully");
}

  // for the class geting

  @GetMapping("/classes")
@PreAuthorize("hasRole('ADMIN')")
public List<ClassEntity> getAllClasses() {
    return classRepository.findAll();
}


//Create Subject API


@PreAuthorize("hasRole('ADMIN')")
@PostMapping("/subjects")
public ResponseEntity<String> createSubject(
        @RequestBody @Valid CreateSubjectRequest request) {

    ClassEntity classEntity = classRepository.findById(request.getClassId())
            .orElseThrow(() -> new RuntimeException("Class not found"));

    Subject subject = new Subject();
    subject.setName(request.getName());
    subject.setClassEntity(classEntity);

    subjectRepository.save(subject);

    return ResponseEntity.ok("Subject created successfully");
}



//Get Subjects by Class

@GetMapping("/subjects/{classId}")
@PreAuthorize("hasRole('ADMIN')")
public List<Subject> getSubjectsByClass(@PathVariable Long classId) {
    return subjectRepository.findByClassEntityId(classId);
}

}

