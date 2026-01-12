package com.example.demo.controller.admin;

import com.example.demo.common.PageResult;
import com.example.demo.common.Result;
import com.example.demo.dto.ClassInfoDTO;
import com.example.demo.service.admin.AdminClassService;
import com.example.demo.service.admin.AdminStudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/class")
public class AdminClassController {

    @Autowired
    private AdminClassService classService;
    @GetMapping("/grades")
    public Result<List<String>> getGrades() {
        return Result.success(classService.getGrades());
    }
    @GetMapping("/majors")
    public Result<List<String>> getMajors() {
        return Result.success(classService.getMajors());
    }
    @GetMapping("/list")
    public Result<PageResult<ClassInfoDTO>> getClasses(@RequestParam Integer pageNum, @RequestParam Integer pageSize, @RequestParam(required = false) String grade, @RequestParam(required = false) String major, @RequestParam(required = false) String className) {
        PageResult<ClassInfoDTO> classes = classService.getClassListByAdmin( pageNum, pageSize, grade, major,className);
        return Result.success(classes);
    }
    @PostMapping("/add")
    public Result<Integer> addClass(@RequestBody ClassInfoDTO classInfoDTO) {
        Integer result = classService.addClass(classInfoDTO);


        return Result.success(result);

    }
    @PutMapping("/edit")
    public Result<String> editClass(@RequestBody ClassInfoDTO classInfoDTO) {

        String result= classService.updateClass(classInfoDTO);

        if(result.equals("修改成功")) return Result.success(result);
        return Result.error(result);
    }
    @DeleteMapping("/delete/{id}")
    public Result<String> deleteClass(@PathVariable Integer id) {
        String result = classService.deleteClass(id);
        if (result.equals("删除成功")) return Result.success(result);
        return Result.error(result);
    }



}
