package org.example.mymybatis.service.impl;

import org.example.mymybatis.model.entity.Student;
import org.example.mymybatis.model.request.StudentRequest;
import org.example.mymybatis.repository.CourseRepository;
import org.example.mymybatis.repository.StudentCourseRepository;
import org.example.mymybatis.repository.StudentRepository;
import org.example.mymybatis.service.StudentService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final StudentCourseRepository studentCourseRepository;

    public StudentServiceImpl(StudentRepository studentRepository, StudentCourseRepository studentCourseRepository){
        this.studentRepository = studentRepository;
        this.studentCourseRepository = studentCourseRepository;
    }

    @Override
    public List<Student> getAllStudent(Integer page, Integer size){
        Integer offset = (page-1)*size;
        return studentRepository.getAllStudent(offset,size);
    };

    @Override
    public Student getStudentById(Long studentId) {
        List<Student> list = studentRepository.getStudentById(studentId);
        return list.isEmpty() ? null : list.getFirst();
    }

    @Override
    public Student updateStudent(Long studentId, StudentRequest request) {
        studentRepository.updateStudent(studentId, request);
        studentCourseRepository.removeAllStudentLinks(studentId);
        if (request.getCourseId() != null) {
            for (Long cId : request.getCourseId()) {
                studentCourseRepository.enroll(studentId, cId);
            }
        }
        return getStudentById(studentId);
    }

    @Override
    public Student addStudent(StudentRequest request) {
        Student student = studentRepository.addStudent(request);
        Long newId = student.getStudentId();
        if (request.getCourseId() != null) {
            for (Long courseId : request.getCourseId()) {
                studentCourseRepository.enroll(newId, courseId);
            }
        }
        return getStudentById(newId);
    }

    @Override
    public Integer deleteStudentById(Long studentId) {
        return studentRepository.deleteStudentById(studentId);
    }
}
