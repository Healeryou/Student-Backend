package com.example.demo.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.sql.Date;

@Data
public class AdminGraDTO {
    private Integer id;
    private String studentId;
    private String name;
    private String major;
    private String className;
    private String directionType;
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", timezone = "GMT")
    private Date submitTime;
    private String status;
}
