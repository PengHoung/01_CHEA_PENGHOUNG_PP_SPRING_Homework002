package org.example.mymybatis.controller;

import org.example.mymybatis.model.entity.Instructor;
import org.example.mymybatis.model.entity.Student;
import org.example.mymybatis.model.request.InstructorRequest;
import org.example.mymybatis.model.request.StudentRequest;
import org.example.mymybatis.model.response.ApiResponse;
import org.example.mymybatis.service.InstructorService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/api/v1/instructors")
public class InstructorController {
    private final InstructorService instructorService;
    public InstructorController (InstructorService instructorService){
        this.instructorService = instructorService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Instructor>>> getAllInstructor(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size) {
        List<Instructor> instructors = instructorService.getAllInstructor(page, size);
        ApiResponse<List<Instructor>> response = ApiResponse.<List<Instructor>>builder()
                .success(true)
                .message("Instructors retrieved successfully")
                .status(HttpStatus.OK)
                .payload(instructors)
                .timestamp(Instant.now())
                .build();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{instructor-id}")
    public ResponseEntity<ApiResponse<Instructor>> getInstructorById(@PathVariable("instructor-id") Long instructorId) {
        Instructor instructor = instructorService.getInstructorById(instructorId);
        ApiResponse<Instructor> response = ApiResponse.<Instructor>builder()
                .success(true)
                .message("Instructor retrieved successfully")
                .status(HttpStatus.OK)
                .payload(instructor)
                .timestamp(Instant.now())
                .build();

        return ResponseEntity.ok(response);
    }

    @PutMapping("/{instructor-id}")
    public ResponseEntity<ApiResponse<Instructor>> updateInstructorById(
            @PathVariable("instructor-id") Long instructorId,
            @RequestBody InstructorRequest request) {
        Instructor updated = instructorService.updateInstructorById(instructorId, request);
        ApiResponse<Instructor> response = ApiResponse.<Instructor>builder()
                .success(true)
                .message("Instructor updated successfully")
                .status(HttpStatus.OK)
                .payload(updated)
                .timestamp(Instant.now())
                .build();
        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Instructor>> addInstructor(@RequestBody InstructorRequest request) {
        Instructor newInstructor = instructorService.addInstructor(request);
        ApiResponse<Instructor> response = ApiResponse.<Instructor>builder()
                .success(true)
                .message("Instructor created successfully")
                .status(HttpStatus.CREATED)
                .payload(newInstructor)
                .timestamp(Instant.now())
                .build();
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @DeleteMapping("/{instructor-id}")
    public ResponseEntity<ApiResponse<Long>> deleteInstructorById(@PathVariable("instructor-id") Long instructorId) {
        instructorService.deleteInstructorById(instructorId);
        ApiResponse<Long> response = ApiResponse.<Long>builder()
                .success(true)
                .message("Instructor deleted successfully")
                .status(HttpStatus.OK)
                .payload(instructorId)
                .timestamp(Instant.now())
                .build();
        return ResponseEntity.ok(response);
    }


}
