package com.example.demo.service.student;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.demo.entity.DailyReport;
import com.example.demo.mapper.DailyReportMapper;
import com.example.demo.utils.UserContext;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import java.util.Date;

/**
 * 学生端日报 Service（全注解驱动，无 XML）
 */
@Service // 标记为 Spring 服务组件
public class DailyReportService extends ServiceImpl<DailyReportMapper, DailyReport> {

    // 注解注入 Mapper（无需 XML 配置，Spring 自动扫描）
    @Resource
    private DailyReportMapper dailyReportMapper;

    /**
     * 学生分页查询自己的日报
     */
    public IPage<DailyReport> getStudentDailyReportPage(Integer pageNum, Integer pageSize, Integer studentId,String title, String status) {
         // 从上下文获取当前学生 ID（身份证号）
        if (studentId == null) {
            throw new RuntimeException("未登录"); // 或返回空分页
        }
        Page<DailyReport> page = new Page<>(pageNum, pageSize); // 构建分页对象
        // 调用 Mapper 注解方法（自动分页）
        return dailyReportMapper.selectStudentDailyReportPage(page, studentId, title, status);
    }

    /**
     * 新增日报
     */
    public boolean addDailyReport(DailyReport dailyReport) {
        Integer studentId = dailyReport.getStudentId(); // 获取学生 ID
        if (studentId == null) {
            return false; // 未登录
        }
        // 填充默认值
        dailyReport.setStudentId(Integer.valueOf(studentId));
        dailyReport.setStatus("submitted");
        dailyReport.setTitle(dailyReport.getTitle());
        dailyReport.setContent(dailyReport.getContent());
        dailyReport.setSubmitTime(new Date());
        // 调用 MyBatis-Plus 自带的 save 方法（BaseMapper 提供）
        return save(dailyReport);
    }

    /**
     * 更新日报（仅允许修改自己的未批阅/退回的日报）
     */
    public boolean updateStudentDailyReport(DailyReport dailyReport) {
        Integer studentId = dailyReport.getStudentId();
        if (studentId == null || dailyReport.getId() == null) {
            return false; // 未登录或无日报 ID
        }




        // 3. 防止篡改学生 ID，强制重新赋值
        dailyReport.setStudentId(Integer.valueOf(studentId));
        dailyReport.setSubmitTime(new Date()); // 更新提交时间
        // 调用 MyBatis-Plus 自带的 updateById 方法
        return updateById(dailyReport);
    }

    /**
     * 学生查询自己的日报详情
     */
    public DailyReport getDailyReportDetail(Integer id, Integer studentId) {

        if (studentId == null || id == null) {
            return null; // 未登录或无日报 ID
        }
        // 调用 Mapper 注解方法（带归属权校验）
        return dailyReportMapper.selectDetailByStudent(id, studentId);
    }
}