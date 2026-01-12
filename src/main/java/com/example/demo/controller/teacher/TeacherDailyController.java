package com.example.demo.controller.teacher;

import com.example.demo.common.PageResult;
import com.example.demo.common.Result;
import com.example.demo.dto.DailyReviewRequest;
import com.example.demo.dto.dailyConditionDTO;
import com.example.demo.dto.dailyReportDTO;
import com.example.demo.service.teacher.TeacherDailyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.Iterator;
import java.util.List;

@RestController
@RequestMapping("/teacher/daily")
public class TeacherDailyController {
    @Autowired
    private TeacherDailyService teacherDailyService;
    @GetMapping("/stat")
    public Result<List<dailyConditionDTO>> getDailyStat(@RequestParam  @DateTimeFormat(pattern = "yyyy-MM-dd")Date date, @RequestParam Integer userId){
        List<dailyConditionDTO> dailyConditions = teacherDailyService.getDailyStat(date, userId);
        return Result.success(dailyConditions);


    }
    @GetMapping("/list")
    public Result<PageResult<dailyReportDTO>> getDailyList(@RequestParam Integer userId,
                                                           @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") Date date,
                                                           @RequestParam(required = false) String className,
                                                           @RequestParam(required = false) String status,
                                                           @RequestParam Integer pageNum,
                                                           @RequestParam Integer pageSize){
        List<dailyReportDTO> dailyReports = teacherDailyService.getDailyReport(userId, date, className, status, pageNum, pageSize);
        Integer total = teacherDailyService.getDailyReportCount(userId, date, className, status);
        PageResult<dailyReportDTO> pageResult = new PageResult<>(total, dailyReports);
        return Result.success(pageResult);


    }
    @GetMapping("/detail/{id}")
    public Result<dailyReportDTO> getDailyDetail(@PathVariable("id") Integer id){
        dailyReportDTO dailyReport = teacherDailyService.getDailyReportById(id);
        if (dailyReport == null) {
            return Result.error("没有该日报");
        }
        return Result.success(dailyReport);


    }
    @PutMapping("/review")

    public Result<String> updateDaily(@RequestBody DailyReviewRequest request){
        int update = teacherDailyService.updateReportByTeacher(request.getId(), request.getComment(), request.getScore());
        if (update > 0) {
            return Result.success("更新成功");
        }
        return Result.error("更新失败");
    }

}
