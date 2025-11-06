package com.example.ojt01.system.config;

import com.example.ojt01.system.persistence.dao.role.RoleRepository;
import com.example.ojt01.system.persistence.dao.user.CustomUserRepository;
import com.example.ojt01.system.persistence.entity.Customuser;
import com.example.ojt01.system.persistence.entity.Role;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initData(
            CustomUserRepository customUserRepository,
            RoleRepository roleRepository,
            PasswordEncoder passwordEncoder
    ) {
        return args -> {

            // Role Initialization
            Role adminRole = roleRepository.findByName("ADMIN")
                    .orElseGet(() -> {
                        Role newRole = roleRepository.save(new Role(null, "ADMIN"));
                        System.out.println("Created ADMIN role");
                        return newRole;
                    });
            System.out.println("Admin role: " + adminRole.getName());

            Role userRole = roleRepository.findByName("USER")
                    .orElseGet(() -> {
                        Role newRole = roleRepository.save(new Role(null, "USER"));
                        System.out.println("Created USER role");
                        return newRole;
                    });
            System.out.println("User role: " + userRole.getName());

            // Admin User
            if (customUserRepository.findByUsername("admin").isEmpty()) {
                String rawPassword = "admin123";
                String encodedPassword = passwordEncoder.encode(rawPassword);

                Customuser admin = new Customuser();
                admin.setUsername("admin");
                admin.setPassword(encodedPassword);
                admin.setRole(adminRole);
                customUserRepository.save(admin);

                System.out.println("Admin user created:");
                System.out.println("Username: admin");
                System.out.println("Raw password: " + rawPassword);
                System.out.println("Encoded password: " + encodedPassword);
            } else {
                System.out.println("Admin user already exists");
            }

        };
    }
}
