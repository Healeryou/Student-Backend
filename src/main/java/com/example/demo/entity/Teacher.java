package com.example.demo.entity;

import java.util.Date;

public class Teacher {
    // 主键ID（教师表唯一标识）
    private Integer id;

    // 工号（代码中用于登录和查询的idCard字段）
    private String teacher_no;

    // 姓名（注册时填写的username）
    private String name;

    // 密码（加密存储）
    private String sex;



    // 职称（如：讲师、副教授等）
    private String title;

    // 教授课程（多个课程用逗号分隔）
    private String major;


    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTeacher_no() {
        return teacher_no;
    }

    public void setTeacher_no(String teacher_no) {
        this.teacher_no = teacher_no;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSex() {
        return sex;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }


}