package upsc.upse.security;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;
import upsc.upse.entity.Admin;
import upsc.upse.entity.Teacher;
import upsc.upse.repository.AdminRepository;
import upsc.upse.repository.TeacherRepository;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final TeacherRepository teacherRepository;
    private final AdminRepository adminRepository;

    @Override
    public UserDetails loadUserByUsername(String email)
            throws UsernameNotFoundException {

        // ✅ FIRST CHECK ADMIN
        Admin admin = adminRepository.findByEmail(email).orElse(null);

        if (admin != null) {
            return User.builder()
                    .username(admin.getEmail())
                    .password(admin.getPassword())
                    .roles(admin.getRole().name()) // ADMIN
                    .build();
        }

        // ✅ THEN CHECK TEACHER
        Teacher teacher = teacherRepository.findByEmail(email)
                .orElseThrow(() ->
                        new UsernameNotFoundException("User not found"));

        return User.builder()
                .username(teacher.getEmail())
                .password(teacher.getPassword())
                .roles(teacher.getRole().name()) // TEACHER
                .build();
    }
}
