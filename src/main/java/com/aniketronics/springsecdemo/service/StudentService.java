package com.aniketronics.springsecdemo.service;

import com.aniketronics.springsecdemo.model.Student;
import com.aniketronics.springsecdemo.repo.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public List<Student> findAll() {
        return studentRepository.findAll();
    }

    public Student findById(Integer id) {
        return studentRepository.findById(id).orElse(null);
    }

    public Student saveOrUpdate(Student student) {
        return studentRepository.save(student);
    }

    public void deleteById(Integer id) {
        studentRepository.deleteById(id);
    }

    public List<Student> searchStudent(String keyword) {
        if(keyword == null || keyword.isEmpty()) {
            return studentRepository.findAll();
        }
        if(keyword.matches("[1-9]\\d*")) {
            List<Student> students;
            try {
                int key = Integer.parseInt(keyword);
                students = studentRepository.findByRollNo(key);
                students.addAll(studentRepository.findByMarks(key));
                return students;
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Invalid student search keyword.");
            }
        }
        return studentRepository.findByNameContainingIgnoreCase(keyword);
    }
}
