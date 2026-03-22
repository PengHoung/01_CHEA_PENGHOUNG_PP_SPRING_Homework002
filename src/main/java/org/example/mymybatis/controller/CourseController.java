package org.example.mymybatis.controller;

import org.example.mymybatis.model.entity.Course;
import org.example.mymybatis.model.entity.Instructor;
import org.example.mymybatis.model.request.CourseRequest;
import org.example.mymybatis.model.request.InstructorRequest;
import org.example.mymybatis.model.response.ApiResponse;
import org.example.mymybatis.service.CourseService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/api/v1/course")
public class CourseController {
    private final CourseService courseService;
    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Course>>> getAllCourse(@RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size) {
        List<Course> courses = courseService.getAllCourse(page, size);
        ApiResponse<List<Course>> response = ApiResponse.<List<Course>>builder()
                .success(true)
                .message("Courses retrieved successfully")
                .status(HttpStatus.OK)
                .payload(courses)
                .timestamp(Instant.now())
                .build();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{course-id}")
    public ResponseEntity<ApiResponse<Course>> getCourseById(@PathVariable("course-id") Long courseId) {
        Course course = courseService.getCourseById(courseId);
        ApiResponse<Course> response = ApiResponse.<Course>builder()
                .success(true)
                .message("Course retrieved successfully")
                .status(HttpStatus.OK)
                .payload(course)
                .timestamp(Instant.now())
                .build();
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{course-id}")
    public ResponseEntity<ApiResponse<Course>> updateCourseById(@PathVariable("course-id") Long courseId,
            @RequestBody CourseRequest request) {
        Course updated = courseService.updateCourseById(courseId, request);
        ApiResponse<Course> response = ApiResponse.<Course>builder()
                .success(true)
                .message("Course updated successfully")
                .status(HttpStatus.OK)
                .payload(updated)
                .timestamp(Instant.now())
                .build();
        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Course>> addCourse(@RequestBody CourseRequest request) {
        Course newCourse = courseService.addCourse(request);
        ApiResponse<Course> response = ApiResponse.<Course>builder()
                .success(true)
                .message("Course created successfully")
                .status(HttpStatus.CREATED)
                .payload(newCourse)
                .timestamp(Instant.now())
                .build();
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @DeleteMapping("/{course-id}")
    public ResponseEntity<ApiResponse<Long>> deleteCourseById(@PathVariable("course-id") Long courseId) {
        courseService.deleteCourseById(courseId);
        ApiResponse<Long> response = ApiResponse.<Long>builder()
                .success(true)
                .message("Course deleted successfully")
                .status(HttpStatus.OK)
                .payload(courseId)
                .timestamp(Instant.now())
                .build();
        return ResponseEntity.ok(response);
    }
}
