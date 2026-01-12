package com.example.demo.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * 签到记录返回VO（前端显示用）
 */
@Data
public class SignRecordVO {
    private Long id; // 记录ID
    private String studentId; // 学生ID
    private Integer signId; // 签到配置ID
    private String title; // 签到主题（来自SignConfig）
    private String status; // 签到状态（字符串形式：normal/absent）
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime signTime; // 签到时间
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime startTime; // 签到开始时间（来自SignConfig）
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime createTime; // 记录创建时间
}