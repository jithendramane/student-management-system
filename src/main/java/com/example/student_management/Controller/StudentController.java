package com.example.student_management.Controller;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.student_management.Entity.Student;
import com.example.student_management.Service.StudentService;

import jakarta.validation.Valid;
import com.example.student_management.DTO.StudentRequestDto;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.List;
import org.springframework.web.bind.annotation.PathVariable;


@RestController
public class StudentController {
    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }
    
    @PostMapping
    public String addStudent(@Valid @RequestBody StudentRequestDto studentDto) {
         studentService.addStudent(studentDto);
         return "Student added successfully";
    }

    @GetMapping
    public List<StudentRequestDto> getallstudents(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "5") int size) {
        return studentService.getAllStudents(page, size);
    }

    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Long id) {
        return studentService.getStudentById(id);
    }
    
    
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return "Student deleted successfully";  
    }
}
