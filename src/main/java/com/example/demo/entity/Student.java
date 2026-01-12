package com.example.demo.entity;
import java.util.Date;

public class Student {
    // 主键ID（学生表唯一标识）
    private Integer id;

    // 工号（代码中用于登录和查询的idCard字段）
    private String student_no;

    // 姓名（注册时填写的username）
    private String student_name;

    // 密码（加密存储）
    private String sex;

    // 角色标识（固定为"student"）
   private Integer class_id;
    private String email;
    private String phone;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getStudent_no() {
        return student_no;
    }

    public void setStudent_no(String student_no) {
        this.student_no = student_no;
    }

    public String getSex() {
        return sex;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }

    public String getStudent_name() {
        return student_name;
    }

    public void setStudent_name(String student_name) {
        this.student_name = student_name;
    }

    public Integer getClass_id() {
        return class_id;
    }

    public void setClass_id(Integer class_id) {
        this.class_id = class_id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}