package upsc.upse.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import upsc.upse.entity.Admin;

import java.util.Optional;

public interface AdminRepository extends JpaRepository<Admin, Long> {

    Optional<Admin> findByEmail(String email);

    boolean existsByEmail(String email);
}

