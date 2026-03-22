package org.example.mymybatis.service.impl;

import org.example.mymybatis.model.entity.Course;
import org.example.mymybatis.model.request.CourseRequest;
import org.example.mymybatis.repository.CourseRepository;
import org.example.mymybatis.service.CourseService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.List;

@Service
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;
    public CourseServiceImpl(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    @Override
    public List<Course> getAllCourse(Integer page, Integer size) {
        Integer offset = (page-1)*size;
        return courseRepository.getAllCourse( size,offset);
    }

    @Override
    public Course getCourseById(Long courseId) {
        List<Course> courses = Collections.singletonList(courseRepository.getCourseById(courseId));
        return courses.getFirst();
    }

    @Override
    public Course updateCourseById(Long courseId, CourseRequest request) {
        courseRepository.updateCourseById(courseId, request);
        return getCourseById(courseId);
    }

    @Override
    public Course addCourse(CourseRequest request) {
        Course course = courseRepository.addCourse(request);
        return getCourseById(course.getCourseId());
    }

    @Override
    public void deleteCourseById(Long courseId) {
        courseRepository.deleteCourseById(courseId);
    }
}
