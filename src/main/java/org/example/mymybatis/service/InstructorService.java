package org.example.mymybatis.service;
import org.example.mymybatis.model.entity.Instructor;
import org.example.mymybatis.model.request.InstructorRequest;
import java.util.List;

public interface InstructorService {
    List<Instructor> getAllInstructor(Integer page, Integer size);
    Instructor getInstructorById(Long instructorId);
    Instructor updateInstructorById(Long instructorId, InstructorRequest request);
    Instructor addInstructor(InstructorRequest request);
    void deleteInstructorById(Long instructorId);


}
