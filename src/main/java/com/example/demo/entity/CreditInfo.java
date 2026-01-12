package com.example.demo.entity;

import lombok.Data;

import java.util.List;

@Data
public class CreditInfo {
    private double totalCompleted;    // 已修总学分
    private double totalRequired;     // 毕业所需总学分
    private List<CreditTypeInfo> creditTypes; // 各类型学分信息
}