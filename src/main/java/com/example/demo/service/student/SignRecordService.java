// 在 SignRecordService.java 文件顶部添加包声明下的新类（推荐方式）

package com.example.demo.service.student;

import com.example.demo.common.PageResult;
import com.example.demo.dto.SignRecordDTO;
import com.example.demo.entity.SignConfig;
import com.example.demo.entity.SignRecord;
import com.example.demo.mapper.SignRecordMapper;
import com.example.demo.vo.SignRecordVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Optional;

@Service
public class SignRecordService {

    @Autowired
    private SignRecordMapper signRecordMapper;

    @Autowired
    private SignConfigService signConfigService;

    /**
     * 分页查询学生签到记录
     */
    public PageResult<SignRecordVO> getStudentSignRecords(
            Integer pageNum,
            Integer pageSize,
            Integer studentId,
            LocalDateTime startDate,
            LocalDateTime endDate,
            String status) {

        // 1. 参数校验（默认值处理）
        if (pageNum == null || pageNum < 1) pageNum = 1;
        if (pageSize == null || pageSize < 1) pageSize = 10;
        if (studentId == null ) {
            throw new RuntimeException("学生ID不能为空");
        }

        // 2. 解析日期参数（为空则查所有时间）
        LocalDateTime start;
        LocalDateTime end;
        if (startDate == null || endDate == null) {
            // 未传日期：默认查询近30天（避免用MIN/MAX导致数据库日期溢出）
            end = LocalDateTime.now();
            start = end.minusDays(30);
        } else {
            // 已传日期：校验开始时间<=结束时间
            if (startDate.isAfter(endDate)) {
                throw new RuntimeException("开始时间不能晚于结束时间");
            }
            start = startDate;
            end = endDate;
        }

        // 3. 计算分页偏移量（关键：offset = (页码-1) * 每页条数）
        Integer offset = (pageNum - 1) * pageSize;

        // 4. 调用 Mapper 查询数据（参数顺序与 Mapper 一致）
        List<SignRecordVO> recordList = signRecordMapper.selectStudentSignRecords(
                studentId,
                status,
                start,    // 对应 Mapper 的 @Param("start")
                end,      // 对应 Mapper 的 @Param("end")
                offset,   // 对应 Mapper 的 @Param("offset")（新增）
                pageSize  // 对应 Mapper 的 @Param("pageSize")
        );

        // 5. 查询总条数（用于前端分页）
        Integer total = signRecordMapper.selectStudentSignRecordsCount(
                studentId,
                status,
                start,
                end
        );

        // 6. 封装分页结果返回
        return new PageResult<>(total, recordList);
    }

    /**
     * 学生提交签到（新增或更新状态）
     */
    public static final String SIGN_STATUS_ABSENT = "absent";  // 未签到（预生成状态）
    public static final String SIGN_STATUS_NORMAL = "normal"; // 已签到（目标状态）

    @Transactional(rollbackFor = Exception.class)
    public void submitSign(SignRecordDTO dto) {
        org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(getClass());
        java.time.format.DateTimeFormatter timeFormatter = java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        // 1. 入参校验（保持严谨）
        if (dto == null) throw new RuntimeException("签到参数不能为空");
        Integer studentId = dto.getStudentId();
        Integer signId = dto.getSignId();

        if (studentId == null ) {
            throw new RuntimeException("学生ID不能为空");
        }
        if (signId == null) {
            throw new RuntimeException("签到任务ID不能为空");
        }

        // 2. 校验签到配置是否有效（优化时间显示格式）


        // 3. 关键逻辑：直接更新预生成的absent状态为normal（固定新状态）
        log.info("学生签到请求：studentId={}, signId={}, 当前时间={}",
                studentId, signId, LocalDateTime.now().format(timeFormatter));

        // 只更新「学生ID+签到ID+状态为absent」的记录，确保幂等性
        LocalDateTime now = LocalDateTime.now(); // 补充定义 now
        int updateCount = signRecordMapper.updateAbsentToNormal(studentId, signId, now, SIGN_STATUS_ABSENT, SIGN_STATUS_NORMAL);

        // 4. 结果校验（明确不同场景提示）
        if (updateCount > 0) {
            log.info("签到成功：studentId={}, signId={}，状态已更新为normal", studentId, signId);
            return;
        }



        // 其他情况（无预生成记录）
        throw new RuntimeException("签到失败：未找到你的签到任务记录，请联系老师确认");
    }
    /**
     * 工具方法：解析日期字符串（兼容 yyyy-MM-dd 和 yyyy-MM-dd HH:mm:ss）
     */
    private LocalDateTime parseDate(String dateStr, LocalDateTime defaultValue) {
        if (dateStr == null || dateStr.trim().isEmpty()) {
            return defaultValue;
        }
        try {
            if (dateStr.length() == 10) {
                // 仅日期（yyyy-MM-dd）：解析为当天00:00:00
                return java.time.LocalDate.parse(dateStr).atStartOfDay();
            }
            // 日期时间（yyyy-MM-dd HH:mm:ss）：直接解析
            return LocalDateTime.parse(dateStr);
        } catch (DateTimeParseException e) {
            throw new RuntimeException("日期格式错误，请传入 yyyy-MM-dd 或 yyyy-MM-dd HH:mm:ss");
        }
    }
}

