package com.example.demo.service.teacher;

import com.example.demo.dto.dailyConditionDTO;
import com.example.demo.dto.dailyReportDTO;
import com.example.demo.mapper.DailyReportMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class TeacherDailyService {
    @Autowired
    private DailyReportMapper dailyReportMapper;
    public List<dailyConditionDTO> getDailyStat(Date date, Integer userId){
        List<dailyConditionDTO> dailyStat = dailyReportMapper.getDailyStat(userId, date);
        return dailyStat;
    }
    public List<dailyReportDTO> getDailyReport(Integer userId, Date date, String className, String status, Integer pageNum, Integer pageSize){
        Integer offset = (pageNum - 1) * pageSize;
        List<dailyReportDTO> dailyReportList = dailyReportMapper.selectTeacherDailyReport(userId,date, className, status, offset, pageSize);
        return dailyReportList;
    }
    public Integer getDailyReportCount(Integer userId, Date date, String className, String status){
        return dailyReportMapper.selectTeacherDailyReportCount(userId,date, className, status);
    }
    public dailyReportDTO getDailyReportById(Integer id){
        dailyReportDTO dailyReport = dailyReportMapper.getDetailByTeacher(id);
        return dailyReport;
    }
    public int updateReportByTeacher(Integer id, String comment, Integer score){
        return dailyReportMapper.updateReportByTeacher(id, comment, score);
    }

}
