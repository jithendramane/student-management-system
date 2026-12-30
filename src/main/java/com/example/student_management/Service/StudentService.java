package com.example.student_management.Service;
import com.example.student_management.Exception.StudentNotFoundException;
import java.util.List;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Pageable;
import com.example.student_management.DTO.StudentRequestDto;
import com.example.student_management.Entity.Student;
import com.example.student_management.Repository.StudentRepo;
import com.example.student_management.DTO.StudentDto;

@Service
public class StudentService {

    private final StudentRepo studentRepo;

    public StudentService(StudentRepo studentRepo) {
        this.studentRepo = studentRepo;
    }

    public StudentDto addStudent(StudentRequestDto studentDto) {
        Student student = new Student();
        student.setName(studentDto.getName());
        student.setEmail(studentDto.getEmail());
        student.setPassword(studentDto.getPassword());
        student.setDepartment(studentDto.getDepartment());
        student.setAge(studentDto.getAge());
        Student savedStudent = studentRepo.save(student);
        StudentDto savedStudentDto = new StudentDto();
        savedStudentDto.setName(savedStudent.getName());
        savedStudentDto.setEmail(savedStudent.getEmail());
        savedStudentDto.setDepartment(savedStudent.getDepartment());
        savedStudentDto.setAge(savedStudent.getAge());
        return savedStudentDto;
    }

    public List<StudentDto> getAllStudents(int page, int size) {
    Pageable pageable = PageRequest.of(page, size);
    return studentRepo.findAll(pageable)
            .stream()
            .map(student -> {
                StudentDto s = new StudentDto();
                s.setName(student.getName());
                s.setEmail(student.getEmail());
                s.setDepartment(student.getDepartment());
                s.setAge(student.getAge());
                return s;
            }).toList();
}

    public StudentDto getStudentById(Long id) {
        Student student = studentRepo.findById(id)
                .orElseThrow(() -> new StudentNotFoundException("Student not found with id: " + id));
        StudentDto studentDto = new StudentDto();
        studentDto.setName(student.getName());
        studentDto.setEmail(student.getEmail());
        studentDto.setDepartment(student.getDepartment());
        studentDto.setAge(student.getAge());
        return studentDto;
    }

    public Void deleteStudent(Long id) {
       Student student = studentRepo.findById(id).orElseThrow(() -> new StudentNotFoundException("Student not found with id: " + id));
        studentRepo.delete(student);
        return null;
    }

    public StudentDto updateStudent(Long id, StudentRequestDto studentDto) {
        Student existingStudent = studentRepo.findById(id)
                .orElseThrow(() -> new StudentNotFoundException("Student not found with id: " + id));
        existingStudent.setName(studentDto.getName());
        existingStudent.setEmail(studentDto.getEmail());
        existingStudent.setPassword(studentDto.getPassword());
        existingStudent.setDepartment(studentDto.getDepartment());
        existingStudent.setAge(studentDto.getAge());
        Student updatedStudent = studentRepo.save(existingStudent);
        StudentDto updatedStudentDto = new StudentDto();
        updatedStudentDto.setName(updatedStudent.getName());
        updatedStudentDto.setEmail(updatedStudent.getEmail());
        updatedStudentDto.setDepartment(updatedStudent.getDepartment());
        updatedStudentDto.setAge(updatedStudent.getAge());
        return updatedStudentDto;
    }
}