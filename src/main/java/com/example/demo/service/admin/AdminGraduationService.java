package com.example.demo.service.admin;

import com.example.demo.common.PageResult;
import com.example.demo.dto.AdminGraDTO;
import com.example.demo.dto.GraduationDTO;
import com.example.demo.mapper.GraduationMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Year;
import java.util.*;

@Service
public class AdminGraduationService {
    @Autowired
    private GraduationMapper graduationMapper;
    public PageResult<AdminGraDTO> getGraduationList(String name, String studentId, String className, String major, String status, String directionType, Integer pageNum, Integer pageSize)
    {
        Integer offset = (pageNum - 1) * pageSize;
        List<AdminGraDTO> list = graduationMapper.getGraduationList(name, studentId, className, major, status, directionType, offset, pageSize);
        Integer total = graduationMapper.getGraduationCount(name, studentId, className, major, status, directionType);
        PageResult<AdminGraDTO> pageResult = new PageResult<>(total, list);
        return pageResult;

    }
    public Map<String, Integer> getStatusCount() {
        List<Map<String, Object>> result = graduationMapper.getStatusCountGroupedByStatus();

        Map<String, Integer> statusCount = new HashMap<>();
        int totalCount = 0;

        // 初始化所有状态
        statusCount.put("all", 0);
        statusCount.put("submitted", 0);
        statusCount.put("approved", 0);
        statusCount.put("rejected", 0);

        // 统计各状态数量
        for (Map<String, Object> row : result) {
            String status = (String) row.get("status");
            Long count = (Long) row.get("count");
            Integer countInt = count.intValue();

            statusCount.put(status, countInt);
            totalCount += countInt;
        }

        statusCount.put("all", totalCount);

        return statusCount;
    }
    public GraduationDTO getGraduationDetail(Integer id) {
        return graduationMapper.getGraduationDetail(id);
    }
    public String rejectGraduation(Integer id, String comment) {
       int result = graduationMapper.rejectGraduation(id, comment);
       if(result > 0)
       {
           return "success";
       }
       return "fail";
    }
    public String approveGraduation(Integer id) {
        int result = graduationMapper.approveGraduation(id);
        if(result > 0)
        {
            return "success";
        }
        return "fail";
    }
    public List<Integer> getGrades() {
        return graduationMapper.getGrades();
    }


    public Map<String, Object> getStatistics(String major, Integer grade) {
        Map<String, Object> result = new HashMap<>();

        // 获取总毕业人数（带条件过滤）
        int totalGraduates = graduationMapper.getTotalGraduatesByConditions(major, grade);
        int lastYearTotal = graduationMapper.getLastYearTotalGraduatesByConditions(major, grade);
        double totalGraduatesChange = calculatePercentageChange(totalGraduates, lastYearTotal);

        // 获取各类比率
        int employedCount = graduationMapper.getCountByDestinationTypeAndConditions("employment", major, grade);
        int furtherStudyCount = graduationMapper.getCountByDestinationTypeAndConditions("further_study", major, grade);
        int entrepreneurshipCount = graduationMapper.getCountByDestinationTypeAndConditions("entrepreneurship", major, grade);

        double employmentRate = totalGraduates > 0 ? (double) employedCount / totalGraduates * 100 : 0;
        double furtherStudyRate = totalGraduates > 0 ? (double) furtherStudyCount / totalGraduates * 100 : 0;
        double entrepreneurshipRate = totalGraduates > 0 ? (double) entrepreneurshipCount / totalGraduates * 100 : 0;

        // 获取去年数据用于计算变化率
        int lastYearEmployed = graduationMapper.getLastYearCountByDestinationTypeAndConditions("employment", major, grade);
        int lastYearTotalGraduates = graduationMapper.getLastYearTotalGraduatesByConditions(major, grade);
        double lastYearEmploymentRate = lastYearTotalGraduates > 0 ? (double) lastYearEmployed / lastYearTotalGraduates * 100 : 0;
        double employmentRateChange = employmentRate - lastYearEmploymentRate;

        int lastYearFurtherStudy = graduationMapper.getLastYearCountByDestinationTypeAndConditions("further_study", major, grade);
        double lastYearFurtherStudyRate = lastYearTotalGraduates > 0 ? (double) lastYearFurtherStudy / lastYearTotalGraduates * 100 : 0;
        double furtherStudyRateChange = furtherStudyRate - lastYearFurtherStudyRate;

        int lastYearEntrepreneurship = graduationMapper.getLastYearCountByDestinationTypeAndConditions("entrepreneurship", major, grade);
        double lastYearEntrepreneurshipRate = lastYearTotalGraduates > 0 ? (double) lastYearEntrepreneurship / lastYearTotalGraduates * 100 : 0;
        double entrepreneurshipRateChange = entrepreneurshipRate - lastYearEntrepreneurshipRate;

        // 构造去向分布数据
        List<Map<String, Object>> directionDistribution = new ArrayList<>();
        Map<String, Object> employmentDist = new HashMap<>();
        employmentDist.put("name", "就业");
        employmentDist.put("value", Math.round(employmentRate * 10) / 10.0);
        directionDistribution.add(employmentDist);

        Map<String, Object> furtherStudyDist = new HashMap<>();
        furtherStudyDist.put("name", "升学");
        furtherStudyDist.put("value", Math.round(furtherStudyRate * 10) / 10.0);
        directionDistribution.add(furtherStudyDist);

        Map<String, Object> entrepreneurshipDist = new HashMap<>();
        entrepreneurshipDist.put("name", "创业");
        entrepreneurshipDist.put("value", Math.round(entrepreneurshipRate * 10) / 10.0);
        directionDistribution.add(entrepreneurshipDist);

        Map<String, Object> pendingDist = new HashMap<>();
        pendingDist.put("name", "待就业");
        pendingDist.put("value", Math.round((100 - employmentRate - furtherStudyRate - entrepreneurshipRate) * 10) / 10.0);
        directionDistribution.add(pendingDist);

        // 构造近五年就业率趋势
        List<Map<String, Object>> employmentTrend = new ArrayList<>();
        int currentYear = Calendar.getInstance().get(Calendar.YEAR);
        for (int i = 4; i >= 0; i--) {
            int year = currentYear - i;
            double rate = getEmploymentRateForYearByConditions(year, major);
            Map<String, Object> trendItem = new HashMap<>();
            trendItem.put("year", year);
            trendItem.put("rate", rate);
            employmentTrend.add(trendItem);
        }

        // 组装最终结果
        result.put("totalGraduates", totalGraduates);
        result.put("totalGraduatesChange", Math.round(totalGraduatesChange * 10) / 10.0);
        result.put("employmentRate", Math.round(employmentRate * 10) / 10.0);
        result.put("employmentRateChange", Math.round(employmentRateChange * 10) / 10.0);
        result.put("furtherStudyRate", Math.round(furtherStudyRate * 10) / 10.0);
        result.put("furtherStudyRateChange", Math.round(furtherStudyRateChange * 10) / 10.0);
        result.put("entrepreneurshipRate", Math.round(entrepreneurshipRate * 10) / 10.0);
        result.put("entrepreneurshipRateChange", Math.round(entrepreneurshipRateChange * 10) / 10.0);
        result.put("directionDistribution", directionDistribution);
        result.put("employmentTrend", employmentTrend);

        return result;
    }

    private double getEmploymentRateForYearByConditions(int year, String major) {
        // 查询指定年份的总毕业生数
        int totalGraduates = graduationMapper.getGraduatesCountByYearAndConditions(year, major);

        // 查询指定年份就业人数（destination_type = 'employment'）
        int employedCount = graduationMapper.getEmployedCountByYearAndConditions(year, major);

        // 计算就业率
        if (totalGraduates > 0) {
            return Math.round(((double) employedCount / totalGraduates) * 1000) / 10.0; // 保留1位小数
        }

        return 0.0;
    }


    private double calculatePercentageChange(int current, int previous) {
        if (previous == 0) return 0;
        return ((double)(current - previous) / previous) * 100;
    }
    public List<GraduationDTO> findStudentsByGraduationYears(Integer years) {
        // 获取当前年份
        int currentYear = Year.now().getValue();
        int graduationYear = currentYear - years;

        return graduationMapper.findStudentsByGraduationYear(graduationYear);
    }


}
