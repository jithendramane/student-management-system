package com.example.student_management.Controller;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.http.ResponseEntity;
import com.example.student_management.Service.StudentService;
import jakarta.validation.Valid;
import com.example.student_management.DTO.StudentRequestDto;
import com.example.student_management.DTO. StudentDto;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.List;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.http.HttpStatus;



@RestController
@RequestMapping("/students")
public class StudentController {
    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }
    
    @PostMapping("/add")
    public ResponseEntity<StudentDto> addStudent(@Valid @RequestBody StudentRequestDto studentDto) {
        StudentDto student = studentService.addStudent(studentDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(student);
    }

    @GetMapping("/getall")
    public List<StudentDto> getallstudents(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "5") int size) {
        return studentService.getAllStudents(page, size);
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<StudentDto> getStudentById(@PathVariable Long id) {
        StudentDto student = studentService.getStudentById(id);
        return ResponseEntity.status(HttpStatus.OK).body(student);
    }
    
    
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<StudentDto> updateStudent(@PathVariable Long id, @RequestBody StudentRequestDto details) {
        StudentDto updatedStudent = studentService.updateStudent(id, details);
        return ResponseEntity.status(HttpStatus.OK).body(updatedStudent);
    }
}