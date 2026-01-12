package com.example.demo.service.student;

import com.example.demo.entity.Score;
import com.example.demo.entity.CourseInfo;
import com.example.demo.entity.RetakeCourseInfo;
import com.example.demo.mapper.ScoreMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class ScoreService {

    @Autowired
    private ScoreMapper scoreMapper;

    /**
     * 根据学生ID获取成绩信息
     */
    public Score getScoreByStudentId(Integer studentId, String term) {
        Score score = new Score();


        // 获取总 GPA
        Double totalGpa = scoreMapper.selectTotalGpa(studentId, term);
        score.setTotalGpa(totalGpa != null ? totalGpa : 0.0);

        // 获取不及格科目数
        Integer failCount = scoreMapper.selectFailCount(studentId, term);
        score.setFailCount(failCount != null ? failCount : 0);

        // 获取重修科目数
        Integer retakeCount = scoreMapper.selectRetakeCount(studentId, term);
        score.setRetakeCount(retakeCount != null ? retakeCount : 0);

        // 获取必修课程列表
        List<CourseInfo> requiredCourses = scoreMapper.selectRequiredCourses(studentId, term, "required");
        score.setRequiredCourses(requiredCourses);
        List<CourseInfo> electiveCourses = scoreMapper.selectRequiredCourses(studentId, term, "elective");
        score.setElectiveCourses(electiveCourses);



        // 获取重修课程列表
        List<RetakeCourseInfo> retakeCourses = scoreMapper.selectRetakeCourses(studentId, term);
        score.setRetakeCourses(retakeCourses);

        return score;
    }
}
