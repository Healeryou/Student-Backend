package com.example.demo.entity;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class CourseInfo {
    private String courseName;    // 课程名称
    private double credit;       // 学分
    private double score;        // 分数
    private double gpa;       // 绩点
    private int status;
}
