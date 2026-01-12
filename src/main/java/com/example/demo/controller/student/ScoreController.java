package com.example.demo.controller.student;

import com.example.demo.common.Result;
import com.example.demo.entity.Score;
import com.example.demo.service.student.ScoreService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/student/scores")
public class ScoreController {

    @Autowired
    private ScoreService scoreService;

    @GetMapping
    public Result<Score> getScores(
            @RequestParam Integer studentId,
            @RequestParam(required = false, defaultValue = "") String term) {
        try {
            Score score = scoreService.getScoreByStudentId(studentId, term);
            return Result.success(score);
        } catch (Exception e) {
            return Result.error("获取成绩信息失败: " + e.getMessage());
        }
    }
}
