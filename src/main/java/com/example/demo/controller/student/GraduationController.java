package com.example.demo.controller.student;

import com.example.demo.common.Result;
import com.example.demo.dto.GraduationDTO;
import com.example.demo.dto.SubmitDTO;
import com.example.demo.service.student.GraduationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/student/graduation")
public class GraduationController {
    @Autowired
    private GraduationService graduationService;
    @GetMapping("/checkSubmitted")
    public Result<SubmitDTO> checkSubmitted(@RequestParam Integer studentId) {
        SubmitDTO submitDTO = new SubmitDTO();
        int result = graduationService.checkSubmitted(studentId);
        if(result == 0) {
            submitDTO.setSubmitted(false);
        } else {
            submitDTO.setSubmitted(true);
        }
        return Result.success(submitDTO);
    }
    @GetMapping("/info")
    public Result<GraduationDTO> getInfo(@RequestParam Integer studentId) {
        GraduationDTO graduationDTO = graduationService.getInfo(studentId);

        return Result.success(graduationDTO);
    }
    @PostMapping("/submit")
    public Result<Integer> submit(@RequestBody GraduationDTO graduationDTO) {
        Integer result = graduationService.submit(graduationDTO);
        // 如果是第一次提交，则返回ID；否则不返回
        if (result != null && result > 0) {
            return Result.success(result);
        } else {
            return Result.success(null); // 或者可以返回一个特定的成功状态码表示非首次提交
        }
    }



}
