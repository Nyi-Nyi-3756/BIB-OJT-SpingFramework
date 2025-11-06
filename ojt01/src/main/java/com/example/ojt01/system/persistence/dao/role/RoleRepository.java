package com.example.ojt01.system.persistence.dao.role;

import com.example.ojt01.system.persistence.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findByName(String name);
}
