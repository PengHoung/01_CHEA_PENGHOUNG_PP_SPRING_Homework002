package org.example.mymybatis.repository;
import org.apache.ibatis.annotations.*;
import org.example.mymybatis.model.entity.Instructor;
import org.example.mymybatis.model.request.InstructorRequest;

import java.util.List;

@Mapper
public interface InstructorRepository {
    @Results(id = "instructorMapper", value = {
            @Result(property = "instructorId", column = "instructor_id"),
            @Result(property = "name", column = "instructor_name"),
            @Result(property = "email", column = "instructor_email")
    })
    @Select("""
    SELECT * FROM instructors ORDER BY instructor_id ASC LIMIT #{size} OFFSET #{offset} ;
    """)
    List<Instructor> getAllInstructor(Integer offset, Integer size);

    @ResultMap("instructorMapper")
    @Select("""
    SELECT * FROM instructors WHERE instructor_id = #{instructorId};
    """)
    List<Instructor> getInstructorById(Long instructorId);

    @ResultMap("instructorMapper")
    @Update("""
     UPDATE instructors SET instructor_name=#{req.name}, instructor_email=#{req.email} WHERE instructor_id=#{instructorId};
    """)
    void updateInstructorById(Long instructorId , @Param("req") InstructorRequest request);

    @ResultMap("instructorMapper")
    @Insert("INSERT INTO instructors (name, email) VALUES (#{name}, #{email})")
    @Options(useGeneratedKeys = true, keyProperty = "instructorId")
    Instructor addInstructor(InstructorRequest request);

    @ResultMap("instructorMapper")
    @Delete("""
    DELETE FROM instructors WHERE instructor_id = #{instructorId};
    """)
    void deleteInstructorById(Long instructorId);



}

