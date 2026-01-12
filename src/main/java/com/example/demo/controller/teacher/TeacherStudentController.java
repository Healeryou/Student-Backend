package com.example.demo.controller.teacher;

import com.example.demo.common.PageResult;
import com.example.demo.common.Result;
import com.example.demo.dto.ClassInfoDTO;
import com.example.demo.dto.ClassNameDTO;
import com.example.demo.dto.StudentDTO;
import com.example.demo.service.teacher.TeacherStudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/teacher/student")
public class TeacherStudentController {
    @Autowired
    private TeacherStudentService studentService;

    @GetMapping("/classes")
    public Result<List<ClassNameDTO>> getClassInfo(@RequestParam Integer userId) {
        return Result.success(studentService.getClassNamesByTeacherId(userId));
    }


    @GetMapping("/list")
    public Result<PageResult<StudentDTO>> getStudents(@RequestParam String name, @RequestParam String no, @RequestParam Integer userId, @RequestParam Integer pageNum, @RequestParam Integer pageSize, @RequestParam String className) {


        return Result.success(studentService.getStudentsByConditions(name, no, className, pageNum, pageSize, userId));
    }

    @DeleteMapping ("/delete/{id}")
    public Result<String> deleteStudent(@PathVariable Integer id) {
        String result = studentService.deleteStudent(id);
        return Result.success(result);
    }
    @PostMapping("/add")
    public Result<String> addStudent(@RequestBody StudentDTO student) {
        String result = studentService.addStudent(
                student.getName(),
                student.getNo(),
                student.getClassName(),
                student.getGender(),
                student.getPhone(),
                student.getEmail()
        );
        return Result.success(result);
    }

    @PutMapping("/edit")
    public Result<String> updateStudent(@RequestBody StudentDTO student) {
        String result = studentService.updateStudent(
                student.getName(),
                student.getNo(),
                student.getClassName(),
                student.getGender(),
                student.getPhone(),
                student.getEmail(),
                student.getId()
        );
        return Result.success(result);
    }

}
