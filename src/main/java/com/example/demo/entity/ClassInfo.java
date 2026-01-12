package com.example.demo.entity;

import lombok.Data;

@Data
public class ClassInfo {
    Integer id;
    String className, grade, major;
    Integer teacher_id;
    Integer studentNum;
}
