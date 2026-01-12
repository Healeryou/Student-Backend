package com.example.demo.controller.teacher;

import com.example.demo.common.Result;
import com.example.demo.entity.Teacher;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import com.example.demo.service.teacher.TeacherService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collections;
@RestController
@RequestMapping("/api/teacher")
public class TeacherController {
    // teacherController.java
    @Autowired
    private TeacherService teacherService;
    @GetMapping("/getIdByCard")
    public Result getIdByCard(String idCard) {
        java.lang.Integer teacherId = teacherService.getTeacherByIdCard(idCard);
        if (teacherId == null) {
            return Result.error("教师工号不存在");
        }
        return Result.success(Collections.singletonMap("id", teacherId));
    }
}
