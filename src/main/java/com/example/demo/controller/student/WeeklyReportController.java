package com.example.demo.controller.student;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.example.demo.common.Result;
import com.example.demo.entity.WeeklyReport;
import com.example.demo.service.student.WeeklyReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * 学生端周报接口
 */
@RestController
@RequestMapping("/student/weekly-report")
public class WeeklyReportController {

    @Autowired
    private WeeklyReportService weeklyReportService;

    /**
     * 分页查询周报
     */
    @GetMapping("/page")
    public Result<Map<String, Object>> getWeeklyReportPage(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = true) Integer studentId,
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String status
           ) {

        // 调用服务层方法获取分页数据
        IPage<WeeklyReport> pageResult = weeklyReportService.getStudentWeeklyReportPage(
                studentId, pageNum, pageSize, title, status);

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
     * 新增周报
     */
    @PostMapping
    public Result<Void> addWeeklyReport(@RequestBody WeeklyReport weeklyReport) {
        boolean success = weeklyReportService.addWeeklyReport(weeklyReport);
        if (success) {
            return Result.success();
        } else {
            return Result.error("新增周报失败");
        }
    }

    /**
     * 更新周报
     */
    @PutMapping
    public Result<Void> updateWeeklyReport(@RequestBody WeeklyReport weeklyReport) {
        // 如果前端没有传递submitTime，后端设置为当前时间
        if (weeklyReport.getSubmitTime() == null) {
            weeklyReport.setSubmitTime(new Date());
        }
        boolean success = weeklyReportService.updateStudentWeeklyReport(weeklyReport);
        if (success) {
            return Result.success();
        } else {
            return Result.error("更新周报失败，可能无权限或状态不允许修改");
        }
    }

    /**
     * 获取周报详情
     */
    @GetMapping("/{id}")
    public Result<WeeklyReport> getWeeklyReportDetail(@PathVariable Integer id, @RequestParam Integer studentId) {
        WeeklyReport detail = weeklyReportService.getWeeklyReportDetail(id, studentId);
        if (detail != null) {
            return Result.success(detail);
        } else {
            return Result.error("周报不存在或无权限查看");
        }
    }
}
