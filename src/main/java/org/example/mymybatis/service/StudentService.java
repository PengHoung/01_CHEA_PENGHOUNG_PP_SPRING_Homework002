package org.example.mymybatis.service;
import org.example.mymybatis.model.entity.Student;
import org.example.mymybatis.model.request.StudentRequest;

import java.util.List;

public interface StudentService {
    List<Student> getAllStudent(Integer page, Integer size);
    Student getStudentById(Long studentId);
    Student updateStudent(Long studentId, StudentRequest request);
    Student addStudent(StudentRequest request);
    Integer deleteStudentById(Long studentId);
}
