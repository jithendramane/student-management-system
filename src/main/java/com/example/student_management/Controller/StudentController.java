package com.example.student_management.Controller;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.http.ResponseEntity;
import com.example.student_management.Entity.Student;
import com.example.student_management.Service.StudentService;
import jakarta.validation.Valid;
import com.example.student_management.DTO.StudentRequestDto;
import com.example.student_management.DTO. StudentDto;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.List;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;



@RestController
@RequestMapping("/students")
public class StudentController {
    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }
    
    @PostMapping("/add")
    public ResponseEntity<StudentDto> addStudent(@Valid @RequestBody StudentRequestDto studentDto) {
        return studentService.addStudent(studentDto);
    }

    @GetMapping("/getall")
    public List<StudentDto> getallstudents(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "5") int size) {
        return studentService.getAllStudents(page, size);
    }

    @GetMapping("/get/{id}")
    public Student getStudentById(@PathVariable Long id) {
        return studentService.getStudentById(id);
    }
    
    
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
       return studentService.deleteStudent(id);
    }

    @PutMapping("/update/{id}")
    public String putMethodName(@PathVariable Long id, @RequestBody StudentRequestDto entity) {
        studentService.updateStudent(id, entity);
        return "Student updated successfully";
    }
}
