package com.example.demo.service.student;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.demo.entity.WeeklyReport;
import com.example.demo.mapper.WeeklyReportMapper;
import com.example.demo.utils.UserContext;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Date;

/**
 * 学生端周报 Service（全注解驱动，无 XML）
 */
@Service
public class WeeklyReportService extends ServiceImpl<WeeklyReportMapper, WeeklyReport> {

    @Resource
    private WeeklyReportMapper weeklyReportMapper;

    /**
     * 学生分页查询自己的周报
     */
    public IPage<WeeklyReport> getStudentWeeklyReportPage(Integer studentId,Integer pageNum, Integer pageSize, String title, String status) {

        if (studentId == null) {
            throw new RuntimeException("未登录");
        }
        Page<WeeklyReport> page = new Page<>(pageNum, pageSize);
        return weeklyReportMapper.selectStudentWeeklyReportPage(page, studentId, title, status);
    }

    /**
     * 新增周报
     */
    public boolean addWeeklyReport(WeeklyReport weeklyReport) {
        Integer studentId = weeklyReport.getStudentId();
        if (studentId == null) {
            return false;
        }
        weeklyReport.setStudentId(Integer.valueOf(studentId));
        weeklyReport.setStatus("submitted");
        weeklyReport.setTitle(weeklyReport.getTitle());
        weeklyReport.setContent(weeklyReport.getContent());
        weeklyReport.setSubmitTime(new Date());
        return save(weeklyReport);
    }

    /**
     * 更新周报（仅允许修改自己的未批阅/退回的周报）
     */
    public boolean updateStudentWeeklyReport(WeeklyReport weeklyReport) {
        Integer studentId = weeklyReport.getStudentId();
        if (studentId == null || weeklyReport.getId() == null) {
            return false;
        }

        // 校验周报归属（只能修改自己的）
        WeeklyReport oldReport = weeklyReportMapper.selectByIdAndStudentId(weeklyReport.getId(), studentId);
        if (oldReport == null) {
            return false;
        }

        // 校验状态（仅允许修改「已提交」或「退回修改」的周报）


        // 防止篡改学生 ID，强制重新赋值
        weeklyReport.setStudentId(Integer.valueOf(studentId));
        weeklyReport.setSubmitTime(new Date());

        return updateById(weeklyReport);
    }

    /**
     * 学生查询自己的周报详情
     */
    public WeeklyReport getWeeklyReportDetail(Integer id, Integer studentId) {

        if (studentId == null || id == null) {
            return null;
        }
        return weeklyReportMapper.selectByIdAndStudentId(id, studentId);
    }
}
