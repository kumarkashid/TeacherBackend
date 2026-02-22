package upsc.upse.service;

import lombok.RequiredArgsConstructor;
import upsc.upse.dto.AdminRegisterRequest;
import upsc.upse.entity.Admin;
import upsc.upse.entity.Role;
import upsc.upse.repository.AdminRepository;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AdminService {

    private final AdminRepository adminRepository;
    private final PasswordEncoder passwordEncoder;

    public void registerAdmin(AdminRegisterRequest request) {

        if (adminRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Admin already exists");
        }

        Admin admin = new Admin();
        admin.setEmail(request.getEmail());
        admin.setPassword(passwordEncoder.encode(request.getPassword()));
        admin.setRole(Role.ADMIN);

        adminRepository.save(admin);
    }
}

