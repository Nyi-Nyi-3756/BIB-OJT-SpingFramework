package com.example.ojt01.system.web.controller.student;

import com.example.ojt01.system.bl.service.student.StudentService;
import com.example.ojt01.system.web.form.StudentForm;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.*;

@Controller
@RequestMapping("/student")
public class StudentController {

    @Autowired
    private StudentService studentService;

    // Show add student form
    @GetMapping("/add")
    public ModelAndView getStudentRegistrationForm() {
        ModelAndView modelAndView = new ModelAndView("student/addStudent");
        modelAndView.addObject("studentForm", new StudentForm());
        return modelAndView;
    }

    // Save new student
    @PostMapping("/submit")
    public String addStudent(@ModelAttribute("studentForm") StudentForm studentForm) throws IOException {
        MultipartFile file = studentForm.getFile();
        String fileName = null;

        if (file != null && !file.isEmpty()) {
            fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
            Path uploadPath = Paths.get("uploads/studentImage/");
            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }

            try (InputStream inputStream = file.getInputStream()) {
                Path filePath = uploadPath.resolve(fileName);
                Files.copy(inputStream, filePath, StandardCopyOption.REPLACE_EXISTING);
            }
        }

        studentForm.setImage(fileName);
        studentService.doAddStudent(studentForm);
        return "redirect:/student/list";
    }

    // List students
    @GetMapping("/list")
    public ModelAndView getStudentList(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "studentId") String sortField,
            @RequestParam(defaultValue = "asc") String sortDir,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String genderFilter
    ) {
        Sort sort = sortDir.equalsIgnoreCase("asc") ? Sort.by(sortField).ascending()
                : Sort.by(sortField).descending();
        Pageable pageable = PageRequest.of(page, size, sort);

        Page<StudentForm> studentPage = studentService.doSearchAndFilter(keyword, genderFilter, pageable);

        ModelAndView modelAndView = new ModelAndView("student/studentList");
        modelAndView.addObject("studentList", studentPage.getContent());
        modelAndView.addObject("currentPage", page);
        modelAndView.addObject("totalPages", studentPage.getTotalPages());
        modelAndView.addObject("totalItems", studentPage.getTotalElements());
        modelAndView.addObject("sortField", sortField);
        modelAndView.addObject("sortDir", sortDir);
        modelAndView.addObject("reverseSortDir", sortDir.equals("asc") ? "desc" : "asc");
        modelAndView.addObject("keyword", keyword);
        modelAndView.addObject("genderFilter", genderFilter);
        modelAndView.addObject("size", size);

        return modelAndView;
    }

    // Edit student
    @GetMapping("/edit/{id}")
    public ModelAndView editStudent(@PathVariable("id") Long id) {
        StudentForm studentForm = studentService.doGetStudentById(id);
        ModelAndView modelAndView = new ModelAndView("student/editStudent");
        modelAndView.addObject("studentForm", studentForm);
        return modelAndView;
    }

    // Update
    @PostMapping("/update")
    public String updateStudent(@ModelAttribute("studentForm") StudentForm studentForm) throws IOException {
        MultipartFile file = studentForm.getFile();
        String oldFileName = studentForm.getImage();
        String newFileName = oldFileName; // default: keep old image

        if (file != null && !file.isEmpty()) {
            newFileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
            Path uploadPath = Paths.get("uploads/studentImage/");

            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }

            // Save new image file
            try (InputStream inputStream = file.getInputStream()) {
                Path filePath = uploadPath.resolve(newFileName);
                Files.copy(inputStream, filePath, StandardCopyOption.REPLACE_EXISTING);
            }

            // Optional: delete old image file if it exists
            if (oldFileName != null && !oldFileName.isEmpty()) {
                Path oldFilePath = uploadPath.resolve(oldFileName);
                Files.deleteIfExists(oldFilePath);
            }
        }

        studentForm.setImage(newFileName);
        studentService.doUpdateStudent(studentForm);

        return "redirect:/student/list";
    }

    // Delete student
    @GetMapping("/delete/{id}")
    public String deleteStudent(@PathVariable("id") Long id) {
        studentService.doDeleteStudent(id);
        return "redirect:/student/list";
    }
}
