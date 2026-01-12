package com.example.demo.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.dto.dailyConditionDTO;
import com.example.demo.dto.dailyReportDTO;
import com.example.demo.dto.weeklyConditionDTO;
import com.example.demo.dto.weeklyReportDTO;
import com.example.demo.entity.WeeklyReport;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

@Mapper
/**
 * 周报 Mapper（注解方式）
 */
@Repository
public interface WeeklyReportMapper extends BaseMapper<WeeklyReport> {

    /**
     * 学生分页查询自己的周报
     */
    @Select({
            "<script>",
            "SELECT * FROM weekly_report",
            "WHERE student_id = #{studentId}",
            "<if test='title != null and title != \"\"'>AND title LIKE CONCAT('%', #{title}, '%')</if>",
            "<if test='status != null and status != \"\"'>AND status = #{status}</if>",

            "ORDER BY submit_time DESC",
            "</script>"
    })
    IPage<WeeklyReport> selectStudentWeeklyReportPage(
            Page<WeeklyReport> page,
            @Param("studentId") Integer studentId,
            @Param("title") String title,
            @Param("status") String status

    );

    /**
     * 学生查询自己的周报详情
     */
    @Select("SELECT * FROM weekly_report WHERE id = #{id} AND student_id = #{studentId}")
    WeeklyReport selectByIdAndStudentId(@Param("id") Integer id, @Param("studentId") Integer studentId);

    /**
     * 更新周报
     */
    @Update("UPDATE weekly_report SET status = #{status}, teacher_comment = #{comment}, score = #{score} WHERE id = #{id}")
    boolean updateReport(
            @Param("id") Integer id,
            @Param("status") String status,
            @Param("comment") String comment,
            @Param("score") Integer score
    );

    @Select({
            "<script>",
            "SELECT ",
            "c.class_name, ",
            "COUNT(DISTINCT s.id) AS total,  ",
            "COUNT(DISTINCT d.student_id) AS submitted,",
            "(COUNT(DISTINCT s.id) - COUNT(DISTINCT d.student_id)) AS unsubmitted,",
            "IF(COUNT(DISTINCT s.id) = 0, 0, ROUND((COUNT(DISTINCT d.student_id) * 100.0 / COUNT(DISTINCT s.id)), 2)) AS rate",
            "FROM teacher_classes tc ",
            "LEFT JOIN classes c ON tc.class_id = c.id ",
            "LEFT JOIN student s ON s.class_id = c.id ",
            "LEFT JOIN weekly_report d ON s.id = d.student_id AND DATE(d.submit_time)  &gt;= DATE(#{startDate}) AND DATE(d.submit_time) &lt;= DATE(#{endDate})",
            "WHERE tc.teacher_id = #{userId}",
            "GROUP BY c.class_name, c.id ",
            "</script>"
    })
    List<weeklyConditionDTO> getWeeklyStat(
            @Param("userId") Integer userId,
            @Param("startDate") Date startDate,
            @Param("endDate") Date endDate
    );
    /**
     * 7. 教师查询自己所负责的班级的周报列表（修复参数索引越界 + 强制保留核心参数）
     */
    @Select({
            "<script>",
            "SELECT ",
            "d.id AS id, ",
            "d.title, ",
            "d.content, ",
            "d.status, ",
            "d.submit_time, ",
            "d.teacher_comment AS comment, ",
            "d.score, ",
            "s.student_name AS studentName, ",
            "c.class_name AS className, ",
            "s.student_no",
            "FROM teacher_classes tc ",
            "JOIN classes c ON tc.class_id = c.id ",
            "JOIN student s ON s.class_id = c.id ",
            "JOIN weekly_report d ON s.id = d.student_id ",
            "WHERE tc.teacher_id = #{userId,jdbcType=INTEGER} ",
            "<if test='startDate != null and endDate != null'>",
            "  AND d.submit_time  &gt;= #{startDate,jdbcType=TIMESTAMP} ",
            "  AND d.submit_time &lt;= CONCAT(#{endDate,jdbcType=VARCHAR}, ' 23:59:59')",
            "</if>",

            "<if test='className != null and className.trim() != \"\"'>AND c.class_name = #{className,jdbcType=VARCHAR}</if>",
            "<if test='status != null and status.trim() != \"\"'>AND d.status = #{status,jdbcType=VARCHAR}</if>",
            "ORDER BY d.submit_time DESC",
            "LIMIT #{offset}, #{pageSize}",
            "</script>"
    })
    List<weeklyReportDTO> selectTeacherWeeklyReport(
            @Param("userId") Integer userId,
            @Param("startDate") Date startDate,
            @Param("endDate") Date endDate,
            @Param("className") String className,
            @Param("status") String status,
            @Param("offset") Integer offset,
            @Param("pageSize") Integer pageSize
    );
        /*
    8. 教师查询自己所负责的班级的周报数量
     */

    @Select({
            "<script>",
            "SELECT COUNT(d.id)",
            "FROM teacher_classes tc LEFT JOIN classes c ON tc.class_id=c.id",
            "LEFT JOIN student s ON s.class_id=c.id",
            "LEFT JOIN weekly_report d ON s.id=d.student_id",
            "WHERE tc.teacher_id=#{userId}",
            "<if test='startDate != null and endDate != null'>AND d.submit_time  &gt;= #{startDate} AND d.submit_time  &lt; DATE_ADD(#{endDate}, INTERVAL 1 DAY)</if>",

            "<if test='className != null and className != \"\"'>AND c.class_name = #{className}</if>",
            "<if test='status != null and status != \"\"'>AND d.status = #{status}</if>",

            "</script>"
    })
    int selectTeacherWeeklyReportCount(
            @Param("userId") Integer userId,
            @Param("startDate") Date startDate,
            @Param("endDate") Date endDate,
            @Param("className") String className,
            @Param("status") String status

    );

    /**
     * 4. 老师查询周报详情（无学生 ID 限制）
     */
    @Select("SELECT d.id,  title, content, status, submit_time AS submitTime, teacher_comment AS comment, score ,s.student_name AS studentName,c.class_name AS className,s.student_no AS studentNo " +
            "FROM student s LEFT JOIN weekly_report d ON s.id=d.student_id " +
            "LEFT JOIN classes c ON s.class_id=c.id " +
            "WHERE d.id = #{id}")
    weeklyReportDTO getDetailByTeacher(@Param("id") Integer id);

    @Update("UPDATE weekly_report " +
            "SET status = \"scored\", " +
            "teacher_comment = #{comment,jdbcType=VARCHAR}, " +
            "score = #{score,jdbcType=INTEGER}  " +

            "WHERE id = #{id}")
    int updateReportByTeacher(
            @Param("id") Integer id,

            @Param("comment") String comment,
            @Param("score") Integer score
    );


}