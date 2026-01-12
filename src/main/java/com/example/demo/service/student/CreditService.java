package com.example.demo.service.student;

import com.example.demo.entity.CreditInfo;
import com.example.demo.entity.CreditTypeInfo;
import com.example.demo.entity.CourseCreditInfo;
import com.example.demo.mapper.CreditMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class CreditService {

    @Autowired
    private CreditMapper creditMapper;

    /**
     * 根据学生ID获取学分信息
     */
    public CreditInfo getCreditInfoByStudentId(Integer studentId) {
        CreditInfo creditInfo = new CreditInfo();

        // 获取已修总学分
        Double totalCompleted = creditMapper.selectTotalCompleted(studentId);
        creditInfo.setTotalCompleted(totalCompleted != null ? totalCompleted.intValue() : 0);

        // 获取毕业所需总学分
        Double totalRequired = creditMapper.selectTotalRequired();
        creditInfo.setTotalRequired(totalRequired != null ? totalRequired : 0);

        // 获取各类型学分信息
        List<CreditTypeInfo> creditTypes = new ArrayList<>();
        List<String> typeNames = Arrays.asList("required", "elective");

        for (String typeName : typeNames) {
            CreditTypeInfo typeInfo = new CreditTypeInfo();
            typeInfo.setTypeName(typeName);

            // 获取该类型要求学分 - 根据类型调用不同方法
            Double required;
            if ("required".equals(typeName)) {
                required = creditMapper.selectRequired(); // 必修课程使用selectRequired方法
            } else if ("elective".equals(typeName)) {
                required = creditMapper.selectElective(); // 选修课程使用selectElective方法
            } else {
                required = 0.0;
            }
            typeInfo.setRequired(required != null ? required.intValue() : 0);

            // 获取该类型已修学分
            Double completed = creditMapper.selectCompletedByType(studentId, typeName);
            typeInfo.setCompleted(completed != null ? completed.intValue() : 0);

            // 获取已完成课程列表
            List<CourseCreditInfo> completedCourses = creditMapper.selectCompletedCourses(studentId, typeName);
            typeInfo.setCompletedCourses(completedCourses);

            // 获取未完成课程列表
            List<CourseCreditInfo> uncompletedCourses = creditMapper.selectUncompletedCourses(studentId, typeName);
            typeInfo.setUncompletedCourses(uncompletedCourses);

            creditTypes.add(typeInfo);
        }

        creditInfo.setCreditTypes(creditTypes);
        return creditInfo;
    }
}
