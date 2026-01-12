package com.example.demo.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Date;

/**
 * 签到配置表实体（老师创建的签到任务）
 */
@Data
@TableName("sign_config")
public class SignConfig {
    @TableId(type = IdType.AUTO)
    private Integer id; // 主键ID
    private Integer classId; // 班级ID（关联classes表）
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime startTime;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime endTime; // 签到结束时间（如：09:00:00）
    private Integer teacherId; // 教师身份证号（关联user表）
    private String title;

    private Integer signCount;


}