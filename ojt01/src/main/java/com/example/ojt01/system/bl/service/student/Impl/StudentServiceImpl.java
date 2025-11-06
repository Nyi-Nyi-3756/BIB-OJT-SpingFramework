package com.example.ojt01.system.bl.service.student.Impl;

import com.example.ojt01.system.bl.service.student.StudentService;
import com.example.ojt01.system.persistence.dao.student.StudentRepository;
import com.example.ojt01.system.persistence.entity.Student;
import com.example.ojt01.system.web.form.StudentForm;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.Optional;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepository studentRepository;

    /**
     * Add new student
     */
    @Override
    @Transactional
    public void doAddStudent(StudentForm studentForm) {
        Student student = new Student(studentForm);
        student.setCreatedAt(new Date());
        studentRepository.save(student);
    }

    /**
     * Get all students
     */
    @Override
    public Page<StudentForm> doGetStudentList(Pageable pageable) {
        Page<Student> students = studentRepository.findAll(pageable);
        return students.map(StudentForm::new);
    }

    /**
     * Search and filter students
     */
    @Override
    public Page<StudentForm> doSearchAndFilter(String keyword, String genderFilter, Pageable pageable) {
        boolean hasKeyword = keyword != null && !keyword.isEmpty();
        boolean hasGender = genderFilter != null && !genderFilter.isEmpty() && !"null".equalsIgnoreCase(genderFilter);

        if (!hasKeyword && !hasGender) {
            // no filters, just return all
            return studentRepository.findAll(pageable)
                    .map(StudentForm::new);
        } else if (hasGender) {
            // gender filter + maybe keyword
            int gender = Integer.parseInt(genderFilter);
            return studentRepository.findByNameContainingIgnoreCaseAndGender(
                    hasKeyword ? keyword : "",
                    gender,
                    pageable
            ).map(StudentForm::new);
        } else {
            // keyword only
            return studentRepository.findByNameContainingIgnoreCase(keyword, pageable)
                    .map(StudentForm::new);
        }
    }

    /**
     * Get student by ID
     */
    @Override
    public StudentForm doGetStudentById(Long id) {
        Optional<Student> studentOpt = studentRepository.findById(id);
        return studentOpt.map(StudentForm::new).orElse(null);
    }

    /**
     * Update student
     */
    @Override
    @Transactional
    public void doUpdateStudent(StudentForm studentForm) {
        Optional<Student> studentOpt = studentRepository.findById(Long.valueOf(studentForm.getStudentId()));
        if (studentOpt.isPresent()) {
            Student student = studentOpt.get();
            student.setName(studentForm.getName());
            student.setEmail(studentForm.getEmail());
            student.setAge(studentForm.getAge());
            student.setGender(studentForm.getGender());
            student.setAddress(studentForm.getAddress());
            student.setImage(studentForm.getImage());
            student.setUpdatedAt(new Date());
            studentRepository.save(student);
        }
    }

    /**
     * Delete student
     */
    @Override
    @Transactional
    public void doDeleteStudent(Long id) {
        studentRepository.deleteById(id);
    }
}
