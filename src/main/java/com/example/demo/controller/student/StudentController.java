package com.example.demo.controller.student;

import com.example.demo.common.Result;
import com.example.demo.entity.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import com.example.demo.service.student.StudentService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collections;
@RestController
@RequestMapping("/api/student")
public class StudentController {
    // StudentController.java
    @Autowired
    private StudentService studentService;
    @GetMapping("/getIdByCard")
    public Result getIdByCard(String idCard) {
        java.lang.Integer studentId = studentService.getStudentByIdCard(idCard);
        if (studentId == null) {
            return Result.error("学生工号不存在");
        }
        return Result.success(Collections.singletonMap("id", studentId));
    }
}
