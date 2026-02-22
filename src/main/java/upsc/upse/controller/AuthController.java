package upsc.upse.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import upsc.upse.dto.LoginRequest;
import upsc.upse.dto.TeacherRegisterRequest;
import upsc.upse.entity.ApprovalStatus;
import upsc.upse.entity.Teacher;
import upsc.upse.repository.TeacherRepository;
import upsc.upse.security.JwtUtil;
import upsc.upse.service.TeacherService;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final TeacherService teacherService;
    private final TeacherRepository teacherRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    @PostMapping("/teacher/register")
    public ResponseEntity<String> registerTeacher(
            @RequestBody @Valid TeacherRegisterRequest request) {

        teacherService.registerTeacher(request);
        return ResponseEntity.ok(
                "Teacher registered successfully. Waiting for admin approval."
        );
    }


     @PostMapping("/teacher/login")
    public ResponseEntity<?> loginTeacher(
            @RequestBody LoginRequest request) {

        Teacher teacher = teacherRepository
                .findByEmail(request.getEmail())
                .orElseThrow(() ->
                        new RuntimeException("Invalid credentials"));

        if (!passwordEncoder.matches(
                request.getPassword(), teacher.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        if (teacher.getStatus() != ApprovalStatus.APPROVED) {
            throw new RuntimeException(
                    "Teacher not approved by admin");
        }

        String token = jwtUtil.generateToken(
                teacher.getEmail(),
                teacher.getRole().name()
        );

        return ResponseEntity.ok(
                Map.of(
                        "token", token,
                        "role", teacher.getRole()
                )
        );
    }
}