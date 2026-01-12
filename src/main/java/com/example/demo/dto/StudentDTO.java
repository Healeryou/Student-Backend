package com.example.demo.dto;

import lombok.Data;

@Data
public class StudentDTO {
    private String no;        // 学号
    private String name;      // 姓名
    private String gender;    // 性别
    private String className; // 班级名称
    private String phone;     // 联系方式
    private String email;     // 邮箱
    private Integer id;       // 学生ID（用于删除操作）
}