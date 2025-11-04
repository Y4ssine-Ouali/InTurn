package com.inturn.inturn_app.controller;

import com.inturn.inturn_app.dto.request.StudentCreateRequest;
import com.inturn.inturn_app.dto.request.StudentUpdateRequest;
import com.inturn.inturn_app.dto.response.AuthResponse;
import com.inturn.inturn_app.dto.response.StudentResponse;
import com.inturn.inturn_app.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class StudentController {
    
    private final StudentService studentService;
    
    @PostMapping
    public ResponseEntity<AuthResponse> createStudent(@Valid @RequestBody StudentCreateRequest request) {
        AuthResponse response = studentService.createStudent(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<StudentResponse> getStudentById(@PathVariable Long id) {
        StudentResponse response = studentService.getStudentById(id);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping
    public ResponseEntity<Page<StudentResponse>> getAllStudents(Pageable pageable) {
        Page<StudentResponse> response = studentService.getAllStudents(pageable);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/open-to-work")
    public ResponseEntity<Page<StudentResponse>> getStudentsByOpenToWork(
            @RequestParam Boolean openToWork, Pageable pageable) {
        Page<StudentResponse> response = studentService.getStudentsByOpenToWork(openToWork, pageable);
        return ResponseEntity.ok(response);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<StudentResponse> updateStudent(
            @PathVariable Long id, @Valid @RequestBody StudentUpdateRequest request) {
        StudentResponse response = studentService.updateStudent(id, request);
        return ResponseEntity.ok(response);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }
}
