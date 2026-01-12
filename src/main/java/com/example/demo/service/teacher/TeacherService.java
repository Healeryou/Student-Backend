package com.example.demo.service.teacher;
import com.example.demo.mapper.TeacherMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TeacherService {
    @Autowired
    private TeacherMapper teacherMapper;
    public Integer getTeacherByIdCard(String idCard){
        return teacherMapper.selectByIdCard(idCard).getId();
    };
}
