package com.example.demo.entity;

import lombok.Data;

import java.util.List;

@Data
public class CreditTypeInfo {
    private String typeName;                     // 类型名称
    private Integer required;                    // 要求学分
    private Integer completed;                   // 已修学分
    private List<CourseCreditInfo> completedCourses;   // 已完成课程
    private List<CourseCreditInfo> uncompletedCourses; // 未完成课程
}
