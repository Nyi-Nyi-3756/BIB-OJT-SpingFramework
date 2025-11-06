package com.example.ojt01.system.persistence.dao.user;

import com.example.ojt01.system.persistence.entity.Customuser;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface CustomUserRepository extends JpaRepository<Customuser, Long> {
    Optional<Customuser> findByUsername(String username);
}
