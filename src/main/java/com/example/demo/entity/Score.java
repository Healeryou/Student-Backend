package com.example.demo.entity;

import lombok.Data;
import java.math.BigDecimal;
import java.util.List;

@Data
public class Score {
    private double totalGpa;          // 总 GPA
    private Integer failCount;            // 不及格科目数
    private Integer retakeCount;          // 重修科目数

    private List<CourseInfo> requiredCourses;   // 必修课程列表
    private List<CourseInfo> electiveCourses;   // 选修课程列表
    private List<RetakeCourseInfo> retakeCourses; // 重修课程列表
}



