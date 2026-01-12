package com.example.demo.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.util.Date;

@Data
public class GraduationDTO {
    private Integer id;
    private String name;
    private String stuNo;
    private String className;
    private String major;
    private Integer graduationYear;
    private String destinationType;
    private String companyName;
    private String position;
    private String schoolName;
    private String majorName;
    private String degree;
    private String companyCity;
    private String companyType;
    private String reason;
    private String comment;
    private String status;
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", timezone = "GMT")
    private Date submitTime;
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", timezone = "GMT")
    private Date approveTime;
    private Integer studentId;
    private String email;

}
