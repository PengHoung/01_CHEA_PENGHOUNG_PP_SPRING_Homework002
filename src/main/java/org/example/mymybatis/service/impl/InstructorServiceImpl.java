package org.example.mymybatis.service.impl;

import org.example.mymybatis.model.entity.Instructor;
import org.example.mymybatis.model.request.InstructorRequest;
import org.example.mymybatis.repository.InstructorRepository;
import org.example.mymybatis.service.InstructorService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class InstructorServiceImpl implements InstructorService {
    private final InstructorRepository instructorRepository;
    public InstructorServiceImpl(InstructorRepository instructorRepository) {
        this.instructorRepository = instructorRepository;
    }

    @Override
    public List<Instructor> getAllInstructor(Integer page, Integer size){
        Integer offset = (page-1)*size;
        return instructorRepository.getAllInstructor(offset,size);
    }

    @Override
    public Instructor getInstructorById(Long instructorId) {
        List<Instructor> instructors = instructorRepository.getInstructorById(instructorId);
        return instructors.isEmpty() ? null : instructors.get(0);
    }

    @Override
    public Instructor updateInstructorById(Long instructorId, InstructorRequest request) {
        instructorRepository.updateInstructorById(instructorId, request);
        return getInstructorById(instructorId);
    }

    @Override
    public Instructor addInstructor(InstructorRequest request) {
        Instructor instructor = instructorRepository.addInstructor(request);
        return getInstructorById(instructor.getInstructorId());
    }
    @Override
    public void deleteInstructorById(Long instructorId) {
        instructorRepository.deleteInstructorById(instructorId);
    }
}
