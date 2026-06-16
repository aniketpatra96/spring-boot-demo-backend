package com.aniketronics.springsecdemo.controller;

import com.aniketronics.springsecdemo.model.Student;
import com.aniketronics.springsecdemo.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping("/")
class StudentController {

    private final StudentService studentService;
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping("/")
    public ResponseEntity<List<Student>> home() {
        return new ResponseEntity<>(studentService.findAll(), HttpStatus.OK);
    }

    @GetMapping("/student/{id}")
    public ResponseEntity<Student> getStudent(@PathVariable Integer id) {
        return new ResponseEntity<>(studentService.findById(id), HttpStatus.OK);
    }

    @PostMapping("/addstudent")
    public ResponseEntity<Student> addStudent(@RequestBody Student student) {
        return new ResponseEntity<>(studentService.saveOrUpdate(student), HttpStatus.CREATED);
    }

    @PutMapping("/updatestudent/{id}")
    public ResponseEntity<?> updateStudent(
            @RequestBody Student student,
            @PathVariable Integer id
    ) {
        if(Objects.equals(student.getRollNo(), id))
            return new ResponseEntity<>(studentService.saveOrUpdate(student), HttpStatus.OK);
        return new ResponseEntity<>(
                "Roll Number does not match!!!",
                HttpStatus.BAD_REQUEST
        );
    }

    @DeleteMapping("/deletestudent/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Integer id) {
        studentService.deleteById(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @GetMapping("/searchstudent")
    public ResponseEntity<List<Student>> searchStudent(@RequestParam String keyword) {
        return new ResponseEntity<>(studentService.searchStudent(keyword), HttpStatus.OK);
    }
}
