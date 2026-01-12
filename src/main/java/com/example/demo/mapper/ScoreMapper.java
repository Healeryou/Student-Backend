package com.example.demo.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo.entity.Score;
import com.example.demo.entity.CourseInfo;
import com.example.demo.entity.RetakeCourseInfo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface ScoreMapper extends BaseMapper<Score> {

    /**
     * 查询学生总 GPA
     */
    @Select({
            "<script>",
            "SELECT AVG(gpa) FROM course_score WHERE student_id = #{studentId}",
            "<if test='term != null and term != \"\"'>",
            "AND semester = #{term}",
            "</if>",
            "</script>"
    })
    Double selectTotalGpa(@Param("studentId") Integer studentId, @Param("term") String term);
    /**
     * 查询不及格科目数量
     */
    @Select({
            "<script>",
            "SELECT COUNT(*) FROM course_score WHERE student_id = #{studentId} AND status=3",
            "<if test='term != null and term != \"\"'>",
            "AND semester= #{term}",
            "</if>",
            "</script>"
    })
    Integer selectFailCount(@Param("studentId") Integer studentId, @Param("term") String term);

    /**
     * 查询重修科目数量
     */
    @Select({
            "<script>",
            "SELECT COUNT(*) FROM course_score WHERE student_id = #{studentId} AND (status=1 OR status=2)",
            "<if test='term != null and term != \"\"'>",
            "AND semester = #{term}",
            "</if>",
            "</script>"
    })
    Integer selectRetakeCount(@Param("studentId") Integer studentId, @Param("term") String term);

    /**
     * 查询必修/选修课程列表
     */
    @Select({"<script>",
            "SELECT c.course_name as courseName, c.credit, cs.score, cs.gpa,cs.status",
            "FROM course_score cs",
            "JOIN course c ON cs.course_id = c.id",
            "WHERE cs.student_id = #{studentId} AND c.type = #{type}",
            "<if test='term != null and term != \"\"'>",
            "AND cs.semester = #{term}",
            "</if>",
            "</script>"
    })
    List<CourseInfo> selectRequiredCourses(@Param("studentId") Integer studentId, @Param("term") String term, @Param("type") String type);

 /**
     * 查询重修课程列表
     */
 @Select({
         "<script>",
         "SELECT c.course_name as courseName, c.credit, rc.score as originalScore,",
         "rc.retakeScore as retakeScore, rc.gpa, rc.status",
         "FROM course_score rc",
         "JOIN course c ON rc.course_id = c.id",
         "WHERE rc.student_id = #{studentId} AND status != 0",
         "<if test='term != null and term != \"\"'>",
         "AND rc.semester = #{term}",
         "</if>",
         "</script>"
 })
 List<RetakeCourseInfo> selectRetakeCourses(@Param("studentId") Integer studentId, @Param("term") String term);
}
