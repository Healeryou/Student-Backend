package com.example.demo.entity;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class RetakeCourseInfo {
    private String courseName;       // 课程名称
    private double credit;          // 学分
    private double originalScore;   // 原始分数
    private double   retakeScore;     // 重修分数
    private double gpa;          // 绩点
    private Integer status;           // 状态
}