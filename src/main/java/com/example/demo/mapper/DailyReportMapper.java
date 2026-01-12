package com.example.demo.mapper;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.dto.dailyConditionDTO;
import com.example.demo.dto.dailyReportDTO;
import com.example.demo.entity.DailyReport;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.*;

import java.util.Date;
import java.util.List;

/**
 * 日报 Mapper 接口（全注解实现，无 XML 配置）
 */
@Mapper // 标记为 MyBatis Mapper 接口（或通过启动类 @MapperScan 扫描）
public interface DailyReportMapper extends BaseMapper<DailyReport> {

    /**
     * 1. 学生分页查询自己的日报（带标题、状态筛选）
     */
    @Select({
            "<script>",
            "SELECT id, student_id, title, content, status, submit_time, teacher_comment, score",
            "FROM daily_report",
            "WHERE student_id = #{studentId}",
            "<if test='title != null and title != \"\"'>AND title LIKE CONCAT('%', #{title}, '%')</if>",
            "<if test='status != null and status != \"\"'>AND status = #{status}</if>",
            "ORDER BY submit_time DESC",
            "</script>"
    })
    IPage<DailyReport> selectStudentDailyReportPage(
            Page<DailyReport> page,
            @Param("studentId") Integer studentId,
            @Param("title") String title,
            @Param("status") String status
    );

    /**
     * 2. 根据 ID 和学生 ID 查询日报（校验归属权）
     */
    @Select("SELECT id, student_id, title, content, status, submit_time, teacher_comment, score " +
            "FROM daily_report " +
            "WHERE id = #{id} AND student_id = #{studentId}")
    DailyReport selectByIdAndStudentId(
            @Param("id") Integer id,
            @Param("studentId") String studentId
    );

    /**
     * 3. 教师批阅日报（更新状态、评语、分数）
     */
    @Update("UPDATE daily_report " +
            "SET status = \"scored\", " +
            "teacher_comment = #{comment,jdbcType=VARCHAR}, " +
            "score = #{score,jdbcType=INTEGER}  " +

            "WHERE id = #{id}")
    int updateReportByTeacher(
            @Param("id") Integer id,

            @Param("comment") String comment,
            @Param("score") Integer score
    );

    /**
     * 4. 教师查询日报详情（无学生 ID 限制）
     */
    @Select("SELECT d.id,  title, content, status, submit_time AS submitTime, teacher_comment AS comment, score ,s.student_name AS studentName,c.class_name AS className,s.student_no AS studentNo " +
            "FROM student s LEFT JOIN daily_report d ON s.id=d.student_id " +
            "LEFT JOIN classes c ON s.class_id=c.id " +
            "WHERE d.id = #{id}")
    dailyReportDTO getDetailByTeacher(@Param("id") Integer id);

    /**
     * 5. 学生查询自己的日报详情
     */
    @Select("SELECT id, student_id, title, content, status, submit_time, teacher_comment, score " +
            "FROM daily_report " +
            "WHERE id = #{id} AND student_id = #{studentId}")
    DailyReport selectDetailByStudent(
            @Param("id") Integer id,
            @Param("studentId") Integer studentId
    );

    /**
     * 6. 教师查询自己所负责的班级的日报状态
     */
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
            "LEFT JOIN daily_report d ON s.id = d.student_id AND DATE(d.submit_time) = DATE(#{date})",
            "WHERE tc.teacher_id = #{userId}",
            "GROUP BY c.class_name, c.id ",
            "</script>"
    })
    List<dailyConditionDTO> getDailyStat(
            @Param("userId") Integer userId,
            @Param("date") Date date
    );


/**
 * 7. 教师查询自己所负责的班级的日报列表（修复参数索引越界 + 强制保留核心参数）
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
        "JOIN daily_report d ON s.id = d.student_id ",
        "WHERE tc.teacher_id = #{userId,jdbcType=INTEGER} ",
        "<if test='date != null'>",
        "  AND d.submit_time >= #{date,jdbcType=TIMESTAMP} ",
        "  AND d.submit_time &lt; DATE_ADD(#{date,jdbcType=TIMESTAMP}, INTERVAL 1 DAY)",
        "</if>",
        "<if test='className != null and className.trim() != \"\"'>AND c.class_name = #{className,jdbcType=VARCHAR}</if>",
        "<if test='status != null and status.trim() != \"\"'>AND d.status = #{status,jdbcType=VARCHAR}</if>",
        "ORDER BY d.submit_time DESC",
        "LIMIT #{offset}, #{pageSize}",
        "</script>"
})
List<dailyReportDTO> selectTeacherDailyReport(
        @Param("userId") Integer userId,
        @Param("date") Date date,
        @Param("className") String className,
        @Param("status") String status,
        @Param("offset") Integer offset,
        @Param("pageSize") Integer pageSize
);

    /*
    8. 教师查询自己所负责的班级的日报数量
     */

    @Select({
            "<script>",
            "SELECT COUNT(d.id)",
            "FROM teacher_classes tc LEFT JOIN classes c ON tc.class_id=c.id",
            "LEFT JOIN student s ON s.class_id=c.id",
            "LEFT JOIN daily_report d ON s.id=d.student_id",
            "WHERE tc.teacher_id=#{userId}",
            "<if test='date != null'>AND DATE(d.submit_time) = DATE(#{date})</if>",
            "<if test='className != null and className != \"\"'>AND c.class_name = #{className}</if>",
            "<if test='status != null and status != \"\"'>AND d.status = #{status}</if>",
            "</script>"
    })
    int selectTeacherDailyReportCount(
            @Param("userId") Integer userId,
            @Param("date") Date date,
            @Param("className") String className,
            @Param("status") String status
    );


}
