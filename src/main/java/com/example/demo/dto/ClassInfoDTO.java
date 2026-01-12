package com.example.demo.dto;

import lombok.Data;

@Data
public class ClassInfoDTO {

    private String className, grade, major, teacher;
    private Integer studentNum;
    private Integer class_id;

}