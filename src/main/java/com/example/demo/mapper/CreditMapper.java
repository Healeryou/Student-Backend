package com.example.demo.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo.entity.CourseCreditInfo;
import com.example.demo.entity.CreditInfo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface CreditMapper {

    /**
     * 查询学生已修总学分
     */
    @Select("SELECT SUM(c.credit) FROM course_score cs " +
            "JOIN course c ON cs.course_id = c.id " +
            "WHERE cs.student_id = #{studentId} AND cs.status IN (0, 2)")
    Double selectTotalCompleted(@Param("studentId") Integer studentId);

    /**
     * 查询毕业所需总学分
     */
    @Select("SELECT total_credit FROM credit_progress LIMIT 1")
    Double selectTotalRequired();

    /**
     * 查询某种类型课程的要求学分
     */
    @Select("SELECT total_required_credit FROM credit_progress LIMIT 1 ")
    Double selectRequired();
    /**
     * 获取某种类型课程的选修学分
     */
    @Select("SELECT total_elective_credit FROM credit_progress LIMIT 1 ")
    Double selectElective();

    /**
     * 查询某种类型课程的已修学分
     */
    @Select("SELECT SUM(c.credit) FROM course_score cs " +
            "JOIN course c ON cs.course_id = c.id " +
            "WHERE cs.student_id = #{studentId} AND c.type = #{typeName} AND cs.status IN (0, 2)")
    Double selectCompletedByType(@Param("studentId") Integer studentId, @Param("typeName") String typeName);

    /**
     * 查询某种类型已完成的课程列表
     */
    @Select("SELECT c.course_name as courseName, c.credit " +
            "FROM course_score cs " +
            "JOIN course c ON cs.course_id = c.id " +
            "WHERE cs.student_id = #{studentId} AND c.type = #{typeName} AND cs.status IN (0, 2)" +
            " ORDER BY cs.id DESC")
    List<CourseCreditInfo> selectCompletedCourses(@Param("studentId") Integer studentId, @Param("typeName") String typeName);

    /**
     * 查询某种类型未完成的课程列表
     */
    @Select("SELECT c.course_name as courseName, c.credit " +
            "FROM course c " +
            "WHERE c.type = #{typeName} AND c.id NOT IN (" +
            "SELECT cs.course_id FROM course_score cs " +
            "WHERE cs.student_id = #{studentId} AND cs.status IN (0, 2)" +
            ") " )
    List<CourseCreditInfo> selectUncompletedCourses(@Param("studentId") Integer studentId, @Param("typeName") String typeName);
}
