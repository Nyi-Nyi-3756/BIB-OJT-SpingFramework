package com.example.ojt01.system.persistence.entity;

import com.example.ojt01.system.web.form.StudentForm;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.web.multipart.MultipartFile;

import java.util.Date;

@Setter
@Getter
@Entity
@Table(name = "student_list")
@NoArgsConstructor
@AllArgsConstructor
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long studentId;

    private String name;
    private String email;
    private Integer age;
    private int gender;
    private String address;
    private Date createdAt;
    private Date updatedAt;

    private String image;

    @Transient
    private MultipartFile file;

    // Convert from StudentForm → Student
    public Student(StudentForm studentForm) {
        if (studentForm.getStudentId() != null) {
            this.studentId = Long.valueOf(studentForm.getStudentId());
        }
        this.name = studentForm.getName();
        this.email = studentForm.getEmail();
        this.age = studentForm.getAge();
        this.gender = studentForm.getGender();
        this.address = studentForm.getAddress();
        this.image = studentForm.getImage();
        this.file = studentForm.getFile();
    }
}
