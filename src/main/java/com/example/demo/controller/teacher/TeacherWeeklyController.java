package com.example.demo.controller.teacher;

import com.example.demo.common.PageResult;
import com.example.demo.common.Result;
import com.example.demo.dto.*;
import com.example.demo.service.teacher.TeacherDailyService;
import com.example.demo.service.teacher.TeacherWeeklyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/teacher/weekly")
public class TeacherWeeklyController {
    @Autowired
    private TeacherWeeklyService teacherWeeklyService;
    @GetMapping("/stat")
    public Result<List<weeklyConditionDTO>> getDailyStat(@RequestParam  @DateTimeFormat(pattern = "yyyy-MM-dd")Date startDate, @RequestParam  @DateTimeFormat(pattern = "yyyy-MM-dd")Date endDate, @RequestParam Integer userId){
        List<weeklyConditionDTO> weeklyConditions = teacherWeeklyService.getWeeklyStat(startDate, endDate, userId);
        return Result.success( weeklyConditions);


    }
    @GetMapping("/list")
    public Result<PageResult<weeklyReportDTO>> getDailyList(@RequestParam Integer userId,
                                                           @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") Date startDate,
                                                           @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") Date endDate,
                                                           @RequestParam(required = false) String className,
                                                           @RequestParam(required = false) String status,
                                                           @RequestParam Integer pageNum,
                                                           @RequestParam Integer pageSize){
        List<weeklyReportDTO> dailyReports = teacherWeeklyService.getWeeklyReport(userId, startDate, endDate, className, status, pageNum, pageSize);
        Integer total = teacherWeeklyService.getWeeklyReportCount(userId, startDate, endDate, className, status);
        PageResult<weeklyReportDTO> pageResult = new PageResult<>(total, dailyReports);
        return Result.success(pageResult);


    }
    @GetMapping("/detail/{id}")
    public Result<weeklyReportDTO> getDailyDetail(@PathVariable("id") Integer id){
        weeklyReportDTO weeklyReport = teacherWeeklyService.getWeeklyReportById(id);
        if (weeklyReport == null) {
            return Result.error("没有该周报");
        }
        return Result.success(weeklyReport);


    }
    @PutMapping("/review")

    public Result<String> updateDaily(@RequestBody WeeklyReviewRequest request){
        int update = teacherWeeklyService.updateReportByTeacher(request.getId(), request.getComment(), request.getScore());
        if (update > 0) {
            return Result.success("更新成功");
        }
        return Result.error("更新失败");
    }

}
