package com.example.demo.controller.student;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.example.demo.common.Result;
import com.example.demo.entity.DailyReport;
import com.example.demo.service.student.DailyReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * 学生端日报接口（接收前端传递的 studentId）
 */
@RestController
@RequestMapping("/student/daily-report")
public class DailyReportController {

    @Autowired
    private DailyReportService dailyReportService;

    /**
     * 分页查询日报
     */
    @GetMapping("/page")
    public Result<Map<String, Object>> getDailyReportPage(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) Integer studentId,
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String status) {

        // 调用服务层方法获取分页数据
        IPage<DailyReport> pageResult = dailyReportService.getStudentDailyReportPage(
                pageNum, pageSize, studentId, title, status != null ? status.toString() : null);

        // 构造返回结果
        Map<String, Object> result = new HashMap<>();
        result.put("records", pageResult.getRecords());
        result.put("total", pageResult.getTotal());
        result.put("current", pageResult.getCurrent());
        result.put("size", pageResult.getSize());
        result.put("pages", pageResult.getPages());

        return Result.success(result);
    }

    /**
     * 新增日报
     */
    @PostMapping
    public Result<Void> addDailyReport(@RequestBody DailyReport dailyReport) {
        boolean success = dailyReportService.addDailyReport(dailyReport);
        if (success) {
            return Result.success();
        } else {
            return Result.error("新增日报失败");
        }
    }

    /**
     * 更新日报
     */
    @PutMapping
    public Result<Void> updateDailyReport(@RequestBody DailyReport dailyReport) {
        // 如果前端没有传递submitTime，后端设置为当前时间
        if (dailyReport.getSubmitTime() == null) {
            dailyReport.setSubmitTime(new Date());
        }
        boolean success = dailyReportService.updateStudentDailyReport(dailyReport);
        if (success) {
            return Result.success();
        } else {
            return Result.error("更新日报失败，可能无权限或状态不允许修改");
        }
    }

    /**
     * 获取日报详情
     */
    @GetMapping("/{id}")
    public Result<DailyReport> getDailyReportDetail(@PathVariable Integer id, @RequestParam Integer studentId) {
        DailyReport detail = dailyReportService.getDailyReportDetail(id, studentId);
        if (detail != null) {
            return Result.success(detail);
        } else {
            return Result.error("日报不存在或无权限查看");
        }
    }
}
