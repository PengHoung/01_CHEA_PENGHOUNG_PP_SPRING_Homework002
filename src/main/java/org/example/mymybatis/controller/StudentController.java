package org.example.mymybatis.controller;

import org.example.mymybatis.model.entity.Student;
import org.example.mymybatis.model.request.StudentRequest;
import org.example.mymybatis.model.response.ApiResponse;
import org.example.mymybatis.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;
import tools.jackson.databind.json.JsonMapper;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/v1/student")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService){
        this.studentService = studentService;

    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Student>>> getAllStudents(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size) {
        List<Student> students = studentService.getAllStudent(page, size);
        ApiResponse<List<Student>> response = ApiResponse.<List<Student>>builder().success(true)
                .status(HttpStatus.OK)
                .message("Students retrieved successfully")
                .payload(students)
                .timestamp(Instant.now())
                .build();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/{student-id}")
    public ResponseEntity<ApiResponse<Student>> getStudentById(
            @PathVariable("student-id") Long studentId) {
        Student student = studentService.getStudentById(studentId);
        ApiResponse<Student> response = ApiResponse.<Student>builder()
                .success(true)
                .message("Student retrieved successfully")
                .status(HttpStatus.OK)
                .payload(student)
                .timestamp(Instant.now())
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PutMapping("/{student-id}")
    public ResponseEntity<ApiResponse<Student>> updateStudentById(
            @PathVariable("student-id") Long studentId,
            @RequestBody StudentRequest request) {
        Student updated = studentService.updateStudent(studentId, request);

        ApiResponse<Student> response = ApiResponse.<Student>builder()
                .success(true)
                .message("Student and courses updated successfully")
                .status(HttpStatus.OK)
                .payload(updated)
                .timestamp(Instant.now())
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Student>> addStudent(@RequestBody StudentRequest request) {
        Student student = studentService.addStudent(request);
        ApiResponse<Student> response = ApiResponse.<Student>builder()
                .success(true)
                .status(HttpStatus.CREATED)
                .message("Student enrolled successfully")
                .payload(student)
                .timestamp(Instant.now())
                .build();
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @DeleteMapping("/{student-id}")
    public ResponseEntity<ApiResponse<Integer>> deleteStudentById(@PathVariable("student-id") Long studentId) {
        Integer rowsDeleted = studentService.deleteStudentById(studentId);
        ApiResponse<Integer> response = ApiResponse.<Integer>builder()
                .success(true)
                .status(HttpStatus.OK)
                .message("Student and all related course links removed successfully")
                .payload(rowsDeleted)
                .timestamp(Instant.now())
                .build();
        return ResponseEntity.ok(response);
    }
}
