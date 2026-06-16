package com.aniketronics.springsecdemo.repo;

import com.aniketronics.springsecdemo.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {
    List<Student> findByRollNo(int rollNo);
    List<Student> findByNameContainingIgnoreCase(String name);
    List<Student> findByMarks(int marks);
}
