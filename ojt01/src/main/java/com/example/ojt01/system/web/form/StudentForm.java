package com.example.ojt01.system.web.form;

import com.example.ojt01.system.persistence.entity.Student;
import jakarta.mail.Multipart;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.web.multipart.MultipartFile;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class StudentForm {
    private Integer studentId;
    private String name;
    private String email;
    private Integer age;
    private int gender;
    private String address;

    private String image;
    private MultipartFile file;

    // Convert from Student → StudentForm
    public StudentForm(Student student) {
        this.studentId = student.getStudentId().intValue();
        this.name = student.getName();
        this.email = student.getEmail();
        this.age = student.getAge();
        this.gender = student.getGender();
        this.address = student.getAddress();
        this.image = student.getImage();
        this.file = student.getFile();
    }
}

