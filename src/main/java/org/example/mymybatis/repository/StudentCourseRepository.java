package org.example.mymybatis.repository;
import org.apache.ibatis.annotations.*;
import org.example.mymybatis.model.entity.Course;
import java.util.List;

@Mapper
public interface StudentCourseRepository {
    @Results(id = "studentCourseMapper", value = {
            @Result(property = "courseId", column = "course_id"),
            @Result(property = "name", column = "course_name"),
            @Result(property = "desc", column = "description"),
            @Result(property = "instructor", column = "instructor_id",
                    one = @One(select = "org.example.mymybatis.repository.InstructorRepository.getInstructorById"))
    })
    @Select("""
    SELECT * FROM studentscourse sc INNER JOIN courses c ON sc.course_id = c.course_id WHERE student_id = #{studdentId};
    """)
    List<Course> getCoursesByStudentId(@Param("studentId") Long studentId);

    @Insert("INSERT INTO studentscourse (student_id, course_id) VALUES (#{studentId}, #{courseId})")
    void enroll(@Param("studentId") Long studentId, @Param("courseId") Long courseId);


    @Delete("DELETE FROM studentscourse WHERE student_id = #{studentId}")
    void removeAllStudentLinks(Long studentId);

}
