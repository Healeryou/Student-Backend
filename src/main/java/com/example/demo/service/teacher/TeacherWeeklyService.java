package com.example.demo.service.teacher;

import com.example.demo.dto.weeklyConditionDTO;
import com.example.demo.dto.weeklyReportDTO;
import com.example.demo.mapper.WeeklyReportMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class TeacherWeeklyService {
    @Autowired
    private WeeklyReportMapper WeeklyReportMapper;
    public List<weeklyConditionDTO> getWeeklyStat(Date startDate, Date endDate, Integer userId){
        List<weeklyConditionDTO> WeeklyStat = WeeklyReportMapper.getWeeklyStat(userId, startDate, endDate);
        return WeeklyStat;
    }
    public List<weeklyReportDTO> getWeeklyReport(Integer userId, Date startDate, Date endDate, String className, String status, Integer pageNum, Integer pageSize){
        Integer offset = (pageNum - 1) * pageSize;
        List<weeklyReportDTO> WeeklyReportList = WeeklyReportMapper.selectTeacherWeeklyReport(userId, startDate, endDate, className, status, offset, pageSize);
        return WeeklyReportList;
    }
    public Integer getWeeklyReportCount(Integer userId, Date startDate, Date endDate, String className, String status){
        return WeeklyReportMapper.selectTeacherWeeklyReportCount(userId, startDate, endDate, className, status);
    }
    public weeklyReportDTO getWeeklyReportById(Integer id){
        weeklyReportDTO WeeklyReport = WeeklyReportMapper.getDetailByTeacher(id);
        return WeeklyReport;
    }
    public int updateReportByTeacher(Integer id, String comment, Integer score){
        return WeeklyReportMapper.updateReportByTeacher(id, comment, score);
    }

}
