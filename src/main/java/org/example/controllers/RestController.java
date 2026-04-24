package org.example.controllers;

import org.example.services.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.Map;

@org.springframework.web.bind.annotation.RestController
public class RestController {
    private final StudentService studentService;

    public RestController(StudentService studentService) {
        this.studentService = studentService;
    }

    //TODO http://localhost:8080/save_student
    @PostMapping("/save_student")
    public ResponseEntity.BodyBuilder saveStudent(@RequestBody Map<String, String> map) {
        try {
            studentService.addStudent(map);
            return ResponseEntity.status(HttpStatus.OK);
        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST);
        }
    }
}
