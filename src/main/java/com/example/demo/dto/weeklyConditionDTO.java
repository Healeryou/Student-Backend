package com.example.demo.dto;

import lombok.Data;

@Data
public class weeklyConditionDTO {
    private String className;
    private Integer total;
    private Integer submitted;
    private Integer unSubmitted;
    private Double rate;
}
