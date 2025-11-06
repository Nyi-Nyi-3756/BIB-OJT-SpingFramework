package com.example.ojt01.system.persistence.dao.student;

import com.example.ojt01.system.persistence.entity.Student;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    // Search by name only
    Page<Student> findByNameContainingIgnoreCase(String name, Pageable pageable);

    // Search by name and gender
    Page<Student> findByNameContainingIgnoreCaseAndGender(String name, int gender, Pageable pageable);
}
