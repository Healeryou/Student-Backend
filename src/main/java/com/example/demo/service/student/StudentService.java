package com.example.demo.service.student;
import com.example.demo.mapper.StudentMapper;
import com.example.demo.entity.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentService {
    @Autowired
    private StudentMapper studentMapper;
    public Integer getStudentByIdCard(String idCard){
        return studentMapper.selectByIdCard(idCard).getId();
    };
}
