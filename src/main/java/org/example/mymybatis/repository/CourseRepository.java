package org.example.mymybatis.repository;
import org.apache.ibatis.annotations.*;
import org.example.mymybatis.model.entity.Course;
import org.example.mymybatis.model.request.CourseRequest;

import java.util.List;

@Mapper
public interface CourseRepository {

    @Results(id = "courseMapper", value = {
            @Result(property = "courseId", column = "course_id"),
            @Result(property = "name", column = "course_name"),
            @Result(property = "desc", column = "description"),
            @Result(property = "instructor", column = "instructor_id",
                    one = @One(select = "org.example.mymybatis.repository.InstructorRepository.getInstructorById"))
    })
    @Select("""
    SELECT * FROM courses ORDER BY course_id ASC LIMIT #{size} OFFSET #{offset}
    """)
    List<Course> getAllCourse(Integer size, Integer offset);

    @ResultMap("courseMapper")
    @Select("SELECT * FROM courses WHERE course_id = #{courseId}")
    Course getCourseById(Long courseId);


    @ResultMap("courseMapper")
    @Update("""
     UPDATE courses SET course_name=#{req.name}, description=#{req.desc}, instructor_id = #{req.instructorId}
                        WHERE course_id=#{courseId};
    """)
    void updateCourseById(Long courseId,@Param("req") CourseRequest request);



    @ResultMap("courseMapper")
    @Select("""
    INSERT INTO courses (course_id,course_name, description, instructor_id) VALUES ( default, #{name}, #{desc}, #{instructorId}) RETURNING *
    """)
    Course addCourse(CourseRequest request);

    @ResultMap("courseMapper")
    @Delete("""
    DELETE FROM courses WHERE course_id = #{courseId};
    """)
    void deleteCourseById(Long courseId);
}
