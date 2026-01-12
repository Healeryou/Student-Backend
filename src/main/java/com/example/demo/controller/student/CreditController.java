package com.example.demo.controller.student;

import com.example.demo.common.Result;
import com.example.demo.entity.CreditInfo;
import com.example.demo.service.student.CreditService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/student/credits")
public class CreditController {

    @Autowired
    private CreditService creditService;

    /**
     * 获取学生学分信息
     */
    @GetMapping("/{studentId}")
    public Result<CreditInfo> getCreditInfo(@PathVariable Integer studentId) {
        try {
            CreditInfo creditInfo = creditService.getCreditInfoByStudentId(studentId);
            return Result.success(creditInfo);
        } catch (Exception e) {
            return Result.error("获取学分信息失败: " + e.getMessage());
        }
    }
}
