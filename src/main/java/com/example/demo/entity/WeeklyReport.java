package com.example.demo.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.util.Date;

/**
 * 周报表实体
 */
@Data
@TableName("weekly_report")
public class WeeklyReport {
    @TableId(type = IdType.AUTO)
    private Integer id; // 主键ID
    private Integer studentId; // 学生身份证号（关联user表）
    private String week; // 周次（如：第10周）
    private String title; // 周报标题
    private String content; // 周报内容
    private String status; // 状态（已提交/已批阅/退回修改）
    private Date submitTime; // 提交时间
    private String teacherComment; // 教师评语
    private Integer score; // 分数（0-100）
}