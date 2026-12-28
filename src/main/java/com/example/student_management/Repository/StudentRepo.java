package com.example.student_management.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.student_management.Entity.Student;

public interface StudentRepo extends JpaRepository<Student, Long> {
    
}