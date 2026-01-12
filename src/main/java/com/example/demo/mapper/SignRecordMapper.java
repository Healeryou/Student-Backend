package com.example.demo.mapper;

import com.example.demo.entity.SignRecord;
import com.example.demo.vo.SignRecordVO;
import org.apache.ibatis.annotations.*;
import java.time.LocalDateTime;
import java.util.List;

import static com.example.demo.service.student.SignRecordService.SIGN_STATUS_ABSENT;
import static com.example.demo.service.student.SignRecordService.SIGN_STATUS_NORMAL;

/**
 * 签到记录 Mapper（注解式，无 XML）
 */
@Mapper
public interface SignRecordMapper {

    /**
     * 分页查询学生签到记录（关联 SignConfig 获取主题等信息）
     * 修正点：1. 动态 SQL 加 <script> 标签；2. 参数名统一为 start/end；3. LIMIT 语法修正
     */
    @Select({
            "<script>", // 必须加：告诉 MyBatis 这是动态 SQL
            "SELECT",
            "  r.id,",
            "  r.student_id AS studentId,",
            "  r.sign_id AS signId,",
            "  r.status,",
            "  r.sign_time AS signTime,",
            "  c.title,",
            "  c.start_time AS startTime,",
            "  c.end_time AS endTime",
            "FROM sign_record r",
            "LEFT JOIN sign_config c ON r.sign_id = c.id",
            "WHERE r.student_id = #{studentId}",
            "<if test='status != null and status != \"\"'>AND r.status = #{status}</if>",

            "LIMIT #{offset}, #{pageSize}", // 正确语法：LIMIT 偏移量, 每页条数
            "</script>" // 动态 SQL 结束标签
    })
    @ResultType(SignRecordVO.class) // 指定返回结果类型为 VO
    List<SignRecordVO> selectStudentSignRecords(
            @Param("studentId") Integer studentId,
            @Param("status") String status,
            @Param("start") LocalDateTime start, // 参数名统一为 start（与 SQL、Service 一致）
            @Param("end") LocalDateTime end,     // 参数名统一为 end（与 SQL、Service 一致）
            @Param("offset") Integer offset,     // 新增：分页偏移量（由 Service 计算好传入）
            @Param("pageSize") Integer pageSize);

    /**
     * 查询学生签到记录总数（用于分页计算）
     * 修正点：1. 动态 SQL 加 <script> 标签；2. 参数名统一为 start/end
     */
    @Select({
            "<script>",
            "SELECT COUNT(1)",
            "FROM sign_record r",
            "LEFT JOIN sign_config c ON r.sign_id = c.id",
            "WHERE r.student_id = #{studentId}",
            "<if test='status != null and status != \"\"'>AND r.status = #{status}</if>",
            "<if test='start != null and end != null'>AND r.sign_time BETWEEN #{start} AND #{end}</if>",
            "</script>"
    })
    Integer selectStudentSignRecordsCount(
            @Param("studentId") Integer studentId,
            @Param("status") String status,
            @Param("start") LocalDateTime start,
            @Param("end") LocalDateTime end);

    /**
     * 检查学生是否已对该签到配置签到（防止重复签到）
     */
//    @Select({
//            "SELECT COUNT(1)",
//            "FROM sign_record",
//            "WHERE student_id = #{studentId}",
//            "  AND sign_id = #{signId}"
//    })
//    Integer existsByStudentIdAndSignId(
//            @Param("studentId") String studentId,
//            @Param("signId") Integer signId);

    /**
     * 更新学生签到记录
     */
    @Update("UPDATE sign_record " +
            "SET status = #{newStatus}, sign_time = #{signTime} " +
            "WHERE student_id = #{studentId} " +
            "AND sign_id = #{signId} " +
            "AND status = #{oldStatus}") // 仅更新absent状态，避免重复操作
    int updateAbsentToNormal(
            @Param("studentId") Integer studentId,
            @Param("signId") Integer signId,
            @Param("signTime") LocalDateTime signTime,
            @Param("oldStatus") String oldStatus , // 固定原状态
            @Param("newStatus") String newStatus  // 固定新状态
    );


    /**
     * 统计某签到配置下的总签到记录数（供 SignConfigService 联表使用）
     * 修正点：参数类型改为 Integer（与 sign_config 表的 id 类型一致）
     */
    @Select("SELECT COUNT(1) FROM sign_record WHERE sign_id = #{signId}")
    Integer countBySignId(@Param("signId") Integer signId); // 原 Integer → 改为 Integer（避免类型不匹配）
}
    /**
     * 根据学生ID和签到配置ID更新签到状态和时间
     */
//    @Update("UPDATE sign_record SET status = #{status}, sign_time = NOW() " +
//            "WHERE student_id = #{studentId} AND sign_id = #{signId}")
//    void updateStatusByStudentAndSignId(
//            @Param("studentId") String studentId,
//            @Param("signId") Integer signId,
//            @Param("status") String status);
//}