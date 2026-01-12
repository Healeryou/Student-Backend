package com.example.demo.service.student;

import com.example.demo.dto.GraduationDTO;
import com.example.demo.mapper.GraduationMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class GraduationService {
    @Autowired
    private GraduationMapper graduationMapper;
    public Integer checkSubmitted(Integer studentId) {
        int result = graduationMapper.checkSubmitted(studentId);
        return result;
    }
    public GraduationDTO getInfo(Integer studentId){
        return graduationMapper.getInfo(studentId);
    }

    public Integer submit(GraduationDTO graduationDTO) {
        try {
            // 检查是否已存在记录
            int count = graduationMapper.checkSubmitted(graduationDTO.getStudentId());

            int result;
            if (count > 0) {
                // 更新记录
                result= graduationMapper.updateGraduationInfo(graduationDTO);
                return result > 0 ? graduationDTO.getId() : null;
            } else {
                // 插入新记录
                result = graduationMapper.insertGraduationInfo(graduationDTO);

                return result > 0 ? graduationDTO.getId() : null;
            }


        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}


