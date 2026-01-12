package com.example.demo.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.util.Date;

/**
 * 日报表实体
 */
@Data
@TableName("daily_report")
public class DailyReport {
    @TableId(type = IdType.AUTO)
    private Integer id; // 主键ID
    private Integer studentId;
    private String title; // 日报标题
    private String content; // 日报内容
    private String status; // 状态（已提交/已批阅/退回修改）
    private Date submitTime; // 提交时间
    private String teacherComment; // 教师评语
    private Integer score; // 分数（0-100）
}