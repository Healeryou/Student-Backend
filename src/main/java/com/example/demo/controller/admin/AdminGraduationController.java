package com.example.demo.controller.admin;

import com.example.demo.common.PageResult;
import com.example.demo.common.Result;
import com.example.demo.dto.AdminGraDTO;
import com.example.demo.dto.GraduationDTO;
import com.example.demo.service.admin.AdminGraduationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.mail.MailException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/admin/graduation")
public class AdminGraduationController {
    @Autowired
    private AdminGraduationService adminGraduationService;
    @Autowired
    private JavaMailSender javaMailSender;

    @GetMapping("/list")
    public Result<PageResult<AdminGraDTO>> getGraduationList(@RequestParam String name,
                                                             @RequestParam String studentId,
                                                             @RequestParam String className,
                                                             @RequestParam String major,
                                                             @RequestParam String status,
                                                             @RequestParam String directionType,
                                                             @RequestParam Integer pageNum,
                                                             @RequestParam Integer pageSize) {
        PageResult<AdminGraDTO> list =
                adminGraduationService.getGraduationList(name, studentId, className, major, status, directionType, pageNum, pageSize);
        return Result.success(list);

    }
    @GetMapping("/count")
    public Result<Map<String, Integer>> getStatusCount() {
        Map<String, Integer> statusCount = adminGraduationService.getStatusCount();
        return Result.success(statusCount);
    }
    @GetMapping("/detail/{id}")
    public Result<GraduationDTO> getGraduationDetail(@PathVariable Integer id) {
        GraduationDTO graduationDTO = adminGraduationService.getGraduationDetail(id);
        return Result.success(graduationDTO);
    }
    @PutMapping("/reject")
    public Result<String> rejectGraduation(@RequestBody GraduationDTO graduationDTO) {
        String result = adminGraduationService.rejectGraduation(graduationDTO.getId(), graduationDTO.getComment());
        return Result.success(result);
    }
    @PutMapping("/approve")
    public Result<String> approveGraduation(@RequestBody GraduationDTO graduationDTO) {
        String result = adminGraduationService.approveGraduation(graduationDTO.getId());
        return Result.success(result);
    }
    @GetMapping("/grades")
    public Result<List<Integer>> getGrades() {
        List<Integer> grades = adminGraduationService.getGrades();
        return Result.success(grades);
    }
    @GetMapping("/statistics")
        public Result<Map<String, Object>> getStatistics(@RequestParam String major,@RequestParam Integer grade) {
        Map<String, Object> statistics = adminGraduationService.getStatistics(major, grade);
        return Result.success(statistics);
    }

    @PostMapping("/sendSurvey")
    public ResponseEntity<String> sendSurveyLink(@RequestBody Map<String, Object> request) {
        Integer years = (Integer) request.get("years");
        String surveyLink = (String) request.get("surveyLink");

        // 如果没有提供surveyLink，则使用默认链接
        if (surveyLink == null || surveyLink.isEmpty()) {
            surveyLink = "http://example.com/survey";
        }

        // 根据毕业年限查询学生
        List<GraduationDTO> students = adminGraduationService.findStudentsByGraduationYears(years);

        // 发送问卷链接
        for (GraduationDTO student : students) {
            sendSurveyEmail(student, surveyLink);
        }

        return ResponseEntity.ok("问卷链接已发送");
    }

    private void sendSurveyEmail(GraduationDTO student, String surveyLink) {
        // 邮件内容
        String subject = "问卷调查";
        String body = "亲爱的 " + student.getName() + "，\n\n这是青城博雅毕业追踪问卷，请点击以下链接填写问卷：\n" + surveyLink;

        // 创建邮件对象
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("1300365712@qq.com");
        message.setTo(student.getEmail());  // 学生的邮箱
        message.setSubject(subject);
        message.setText(body);

        // 发送邮件
        try {
            javaMailSender.send(message);
            System.out.println("发送给 " + student.getName() + " 的邮件已发送");
        } catch (MailException e) {
            e.printStackTrace();
            System.out.println("发送邮件失败: " + e.getMessage());
        }
    }

}
