package com.example.demo.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import net.sf.jsqlparser.expression.DateTimeLiteralExpression;

import java.time.LocalDateTime;
import java.util.Date;

/**
 * 签到记录表实体（学生的签到记录）
 */
@Data
@TableName("sign_record")
public class SignRecord {
    @TableId(type = IdType.AUTO)
    public static final String STATUS_NORMAL = "normal";

    private Integer id; // 主键ID
    private String studentId; // 学生身份证号（关联user表）
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime signTime; // 具体签到时间
    private String status; // 签到状态（normal=已签到，absent=未签到）
    private Integer signId;

    public void setStatus(String status) {
        this.status = status;
    }
}