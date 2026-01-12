package com.example.demo.mapper;

import com.example.demo.dto.AddSignDTO;
import com.example.demo.dto.ClassIdDTO;
import com.example.demo.dto.SignDetailDTO;
import com.example.demo.dto.SignListDTO;
import com.example.demo.entity.SignConfig;
import org.apache.ibatis.annotations.*;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

/**
 * 签到配置 Mapper（注解式，无 XML）
 */
@Mapper // 标识为 MyBatis Mapper 接口，Spring 自动扫描
public interface SignConfigMapper {


    /**
     * 根据 ID 查询签到配置
     */
    @Select("SELECT id, title, start_time AS startTime, end_time AS endTime, is_enabled AS enabled " +
            "FROM sign_config " +
            "WHERE id = #{id}")
    SignConfig selectById(@Param("id") Integer id);

    @Select("SELECT id, title, start_time AS startTime, end_time AS endTime, teacher_id, title " +
            "FROM sign_config") // 无 WHERE 条件，查全表
    List<SignConfig> selectAllConfigs(); // 方法名改为「查询所有配置」

    // 修正：添加 sign_config 与 classes 的关联条件 sc.class_id = c.id
    @Select("SELECT sc.id AS id,sc.title,t.name AS teacherName,sc.start_time AS startTime,sc.end_time AS endTime,c.count AS totalNum," +
            "(SELECT count(*) FROM sign_record sr WHERE sr.sign_id = sc.id AND sr.status='normal') AS signedNum," +
            "c.class_name AS className " +
            "FROM teacher t " +
            "LEFT JOIN sign_config sc ON t.id = sc.teacher_id " +  // 先关联教师和签到配置
            "LEFT JOIN classes c ON sc.class_id = c.id " +        // 关键修正：签到配置关联对应的班级
            "WHERE t.id = #{teacherId} " +
            "ORDER BY sc.end_time DESC " +
            "LIMIT #{offset},#{pageSize}")
    List<SignListDTO> getSignConfigByTeacher(@Param("teacherId") Integer teacherId,
                                             @Param("offset") Integer offset, @Param("pageSize") Integer pageSize);

    @Select("SELECT COUNT(*) FROM sign_config WHERE teacher_id = #{teacherId}")
    Integer getSignConfigCountByTeacher(@Param("teacherId") Integer teacherId);

    // 修正：移除重复的 sign_record 关联
    @Select("SELECT s.student_name AS studentName,s.student_no AS studentNo,sr.status AS signStatus " +
            "FROM sign_config sc " +
            "LEFT JOIN student s ON sc.class_id = s.class_id " +  // 签到配置关联班级学生
            "LEFT JOIN sign_record sr ON sr.student_id = s.id AND sr.sign_id = sc.id " +  // 学生签到记录关联（单表关联）
            "WHERE sc.id = #{signId} " +
            "ORDER BY sr.id DESC " +
            "LIMIT #{offset},#{pageSize}")
    List<SignDetailDTO> getSignDetail(@Param("signId") Integer signId,
                                      @Param("offset") Integer offset, @Param("pageSize") Integer pageSize);

    @Select("SELECT c.count FROM sign_config sc LEFT JOIN classes c ON sc.class_id = c.id " +
            "WHERE sc.id = #{signId}")
    Integer getSignDetailCount(@Param("signId") Integer signId);

    @Update("UPDATE sign_config SET end_time = NOW() WHERE id = #{id}")
    int updateSignConfig(@Param("id") Integer id);


    @Insert("INSERT INTO sign_config (title, `desc`, start_time, end_time, class_id, teacher_id) " +
            "VALUES (#{addSignDTO.title}, #{addSignDTO.desc}, #{addSignDTO.startTime}, #{addSignDTO.endTime}, #{addSignDTO.classId}, #{addSignDTO.teacherId})")
    @Options(useGeneratedKeys = true, keyProperty = "addSignDTO.id", keyColumn = "id")
    Integer addSignConfig(@Param("addSignDTO") AddSignDTO addSignDTO);


    @Select("SELECT c.id,c.class_name AS name " +
            "FROM teacher_classes tc LEFT JOIN classes c ON tc.class_id = c.id " +
            "WHERE tc.teacher_id = #{userId}")
    List<ClassIdDTO> getClasses(
            @Param("userId") Integer userId
    );
}