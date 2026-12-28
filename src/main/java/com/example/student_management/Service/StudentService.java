package com.example.student_management.Service;

import java.util.List;

import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Pageable;
import com.example.student_management.DTO.StudentRequestDto;
import com.example.student_management.Entity.Student;
import com.example.student_management.Repository.StudentRepo;

@Service
public class StudentService {

    private final StudentRepo studentRepo;

    public StudentService(StudentRepo studentRepo) {
        this.studentRepo = studentRepo;
    }

    public Student addStudent(StudentRequestDto studentDto) {
        Student student = new Student();
        student.setName(studentDto.getName());
        student.setEmail(studentDto.getEmail());
        student.setPassword(studentDto.getPassword());
        student.setDepartment(studentDto.getDepartment());
        student.setAge(studentDto.getAge());
        return studentRepo.save(student);
    }

    public List<StudentRequestDto> getAllStudents(int page, int size) {
    Pageable pageable = PageRequest.of(page, size);
    return studentRepo.findAll(pageable)
            .stream()
            .map(student -> {
                StudentRequestDto s = new StudentRequestDto();
                s.setName(student.getName());
                s.setEmail(student.getEmail());
                s.setDepartment(student.getDepartment());
                s.setAge(student.getAge());
                return s;
            }).toList();
}

    public Student getStudentById(Long id) {
        return studentRepo.findById(id).orElse(null);
    }

    public void deleteStudent(Long id) {
        studentRepo.deleteById(id);
    }
}