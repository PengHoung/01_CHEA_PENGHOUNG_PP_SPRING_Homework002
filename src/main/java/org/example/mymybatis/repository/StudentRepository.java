package org.example.mymybatis.repository;

import org.apache.ibatis.annotations.*;
import org.example.mymybatis.model.entity.Student;
import org.example.mymybatis.model.request.StudentRequest;

import java.util.List;

@Mapper
public interface StudentRepository {

    @Results(id = "studentMapper", value = {
            @Result(property = "studentId", column = "student_id"),
            @Result(property = "name", column = "student_name"),
            @Result(property = "email", column = "student_email"),
            @Result(property = "phone_number", column = "student_phone"),
            @Result(property = "course", column = "student_id", many = @Many(select =
                    "org.example.mymybatis.repository.StudentCourseRepository.getCoursesByStudentId"))

    })
    @Select("""
    SELECT * FROM students ORDER BY student_id ASC LIMIT #{size} OFFSET #{offset} ;
    """)
    List<Student> getAllStudent(Integer offset, Integer size);

    @ResultMap("studentMapper")
    @Select("""
    SELECT * FROM students WHERE student_id = #{studentId};
    """)
    List<Student> getStudentById(Long studentId);

    @ResultMap("studentMapper")
    @Update("""
    UPDATE students SET name = #{req.name}, email = #{req.email}, phone_number = #{req.phone_number} WHERE student_id = #{id}
    """)
    void updateStudent(@Param("id") Long id, @Param("req") StudentRequest request);

    @ResultMap("studentMapper")
    @Select("""
    INSERT INTO students (student_id, student_name, student_email, student_phone)
    VALUES (default ,#{name}, #{email}, #{phone_number}) RETURNING *
    """)

    Student addStudent(StudentRequest request);

    @ResultMap("studentMapper")
    @Delete("""
    DELETE FROM students WHERE student_id = #{studentId};
    """)
    Integer deleteStudentById(Long studentId);
}
