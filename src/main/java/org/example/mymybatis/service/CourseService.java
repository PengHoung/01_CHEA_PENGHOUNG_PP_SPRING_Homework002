package org.example.mymybatis.service;
import org.example.mymybatis.model.entity.Course;
import org.example.mymybatis.model.request.CourseRequest;
import java.util.List;

public interface CourseService {
    List<Course> getAllCourse(Integer page, Integer size);
    Course getCourseById(Long courseId);
    Course updateCourseById(Long courseId, CourseRequest request);
    Course addCourse(CourseRequest request);
    void deleteCourseById(Long courseId);
}
