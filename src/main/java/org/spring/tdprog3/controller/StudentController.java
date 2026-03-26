package org.spring.tdprog3.controller;

import org.spring.tdprog3.entity.StudentEntity;
import org.spring.tdprog3.service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    public ResponseEntity<List<StudentEntity>> addStudents(@RequestBody List<StudentEntity> students) {
        return ResponseEntity.status(201).body(studentService.addStudents(students));
    }

    @GetMapping
    public ResponseEntity<?> getStudents(@RequestHeader(value = "Accept", required = false) String accept) {
        if (accept != null && accept.trim().equals("text/plain")) {
            return ResponseEntity.ok(String.join(", ", studentService.getStudents()));
        }
        return ResponseEntity.ok(studentService.addStudents(List.of()));
    }
}