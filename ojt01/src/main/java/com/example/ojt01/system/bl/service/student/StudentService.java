package com.example.ojt01.system.bl.service.student;

import com.example.ojt01.system.web.form.StudentForm;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface StudentService {

    void doAddStudent(StudentForm studentForm);

    Page<StudentForm> doGetStudentList(Pageable pageable);

    StudentForm doGetStudentById(Long id);

    void doUpdateStudent(StudentForm studentForm);

    void doDeleteStudent(Long id);

    Page<StudentForm> doSearchAndFilter(String keyword, String genderFilter, Pageable pageable);
}
