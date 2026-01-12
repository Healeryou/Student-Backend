package com.example.demo.controller.admin;

import com.example.demo.common.PageResult;
import com.example.demo.common.Result;
import com.example.demo.dto.ClassNameDTO;
import com.example.demo.entity.Teacher;
import com.example.demo.service.admin.AdminTeacherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/teacher")
public class AdminTeacherController {
    @Autowired
    private AdminTeacherService teacherService;

    @GetMapping("/list")
    public Result<PageResult<Teacher>> getTeachers(@RequestParam String name, @RequestParam String no,  @RequestParam Integer pageNum, @RequestParam Integer pageSize, @RequestParam String major) {


        return Result.success(teacherService.getTeachersByConditions(name, no, major, pageNum, pageSize));
    }

    @DeleteMapping ("/delete/{id}")
    public Result<String> deleteteacher(@PathVariable Integer id) {
        String result = teacherService.deleteteacher(id);
        return Result.success(result);
    }
    @PostMapping("/add")
    public Result<String> addTeacher(@RequestBody Teacher teacher) {
        String result = teacherService.addTeacher(
                teacher.getName(),
                teacher.getTeacher_no(),
                teacher.getMajor(),
                teacher.getSex(),
                teacher.getTitle()
        );
        return Result.success(result);
    }

    @PutMapping("/edit")
    public Result<String> updateteacher(@RequestBody Teacher teacher) {
        String result = teacherService.updateteacher(
                teacher.getName(),
                teacher.getTeacher_no(),
                teacher.getSex(),
                teacher.getMajor(),

                teacher.getTitle(),
                teacher.getId()
        );
        return Result.success(result);
    }

}
