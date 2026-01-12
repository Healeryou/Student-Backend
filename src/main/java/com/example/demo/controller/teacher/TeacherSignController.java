package com.example.demo.controller.teacher;

import com.example.demo.common.PageResult;
import com.example.demo.common.Result;
import com.example.demo.dto.AddSignDTO;
import com.example.demo.dto.ClassIdDTO;
import com.example.demo.dto.SignDetailDTO;
import com.example.demo.dto.SignListDTO;
import com.example.demo.service.teacher.TeacherSignService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/teacher/sign")
@Slf4j
public class TeacherSignController {
    @Autowired
    private TeacherSignService teacherSignService;

    @GetMapping("/list")
    public Result<PageResult<SignListDTO>> getSignConfigByTeacher(@RequestParam Integer pageSize,@RequestParam Integer pageNum,@RequestParam Integer userId){
        Integer total = teacherSignService.getSignConfigCountByTeacher(userId);
        List<SignListDTO> signListDTOS = teacherSignService.getSignConfigByTeacher(userId,  pageSize,pageNum);
        PageResult<SignListDTO> pageResult = new PageResult<>(total, signListDTOS);
        return Result.success(pageResult);
    }
    @GetMapping("/detail")
    public Result<PageResult<SignDetailDTO>> getSignDetail(@RequestParam Integer signId,@RequestParam Integer pageSize,@RequestParam Integer pageNum){
        Integer total = teacherSignService.getSignDetailCount(signId);
        List<SignDetailDTO> signDetailDTOS = teacherSignService.getSignDetail(signId, pageSize, pageNum);
        PageResult<SignDetailDTO> signDetailDTOPageResult = new PageResult<>(total, signDetailDTOS);
        return Result.success(signDetailDTOPageResult);
    }
    @PutMapping("/update/{id}")
    public Result<String> updateSignConfig(@PathVariable("id") Integer id) {
        String result = teacherSignService.updateSignConfig(id);
        return Result.success(result);
    }
    @PostMapping("/add")
    public Result<String> addSignConfig(@RequestBody AddSignDTO addSignDTO) {

        String result = teacherSignService.addSignConfig(addSignDTO);
        return Result.success(result);
    }
    @GetMapping("/classes")
    public Result<List<ClassIdDTO>> getClasses(@RequestParam Integer userId) {
        List<ClassIdDTO> classes = teacherSignService.getClasses(userId);
        return Result.success(classes);
    }
}
