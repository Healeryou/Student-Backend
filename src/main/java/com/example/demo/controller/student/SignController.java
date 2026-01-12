package com.example.demo.controller.student;

import com.example.demo.common.PageResult;
import com.example.demo.common.Result;
import com.example.demo.dto.SignRecordDTO;
import com.example.demo.entity.SignConfig;
import com.example.demo.service.student.SignConfigService;
import com.example.demo.service.student.SignRecordService;
import com.example.demo.vo.SignRecordVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 学生签到接口（对应前端请求路径）
 * 前端 baseURL + prefix = http://localhost:8099/api/student
 * 后端 Controller 前缀 = /sign → 最终接口路径：/api/student/sign/xxx
 */
@RestController
@RequestMapping("/student/sign") // 与前端路径完全匹配：${prefix}/sign
public class SignController {

    @Autowired
    private SignConfigService configService; // 注入学生端签到配置服务（确保包路径正确）

    @Autowired
    private SignRecordService recordService; // 注入学生端签到记录服务

    /**
     * 1. 获取当前有效的签到配置（前端：getSignConfig()）
     * 请求路径：GET http://localhost:8099/api/student/sign/config
     * 返回：当前正在生效的签到配置（含签到人数）
     */
    @GetMapping("/config")
    public Result<List<SignConfig>> getAllConfigs() {
        List<SignConfig> configs = configService.getAllConfigs();
        return Result.success(configs);
    }

    /**
     * 2. 分页查询学生签到记录（前端：getSignRecordList()）
     * 请求路径：GET http://localhost:8099/api/student/sign/records/page
     * 前端参数：pageNum（必填）、pageSize（必填）、studentId（必填）、startDate（可选）、endDate（可选）、status（可选）
     * 返回：分页后的签到记录列表（含签到配置信息）
     */
    @GetMapping("/records/page")
    public Result<PageResult<SignRecordVO>> getSignRecords(
            // 给参数加默认值，避免前端漏传报错
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam Integer studentId, // 学生ID必填，前端必须传
            @RequestParam(required = false) LocalDateTime startDate,
            @RequestParam(required = false) LocalDateTime endDate,
            @RequestParam(required = false) String status) {

        // 调用Service查询，返回分页结果
        PageResult<SignRecordVO> recordPage = recordService.getStudentSignRecords(
                pageNum, pageSize, studentId, startDate, endDate, status);

        return Result.success(recordPage);
    }

    /**
     * 3. 学生提交签到（前端：signIn()）
     * 请求路径：POST http://localhost:8099/api/student/sign/record
     * 请求体：{ studentId: "xxx", signId: 1, ... }（对应 SignRecordDTO）
     * 返回：签到成功/失败提示
     */
    @PostMapping("/record")
    public Result<?> submitSign(@RequestBody SignRecordDTO signRecordDTO) {
        try {
            // 调用Service执行签到逻辑（新增/更新状态）
            recordService.submitSign(signRecordDTO);
            return Result.success("签到成功！");
        } catch (RuntimeException e) {
            // 捕获业务异常（如重复签到、不在时间范围），返回错误信息
            return Result.error(e.getMessage());
        }
    }
}