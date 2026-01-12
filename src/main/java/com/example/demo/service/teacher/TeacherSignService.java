package com.example.demo.service.teacher;

import com.example.demo.dto.AddSignDTO;
import com.example.demo.dto.ClassIdDTO;
import com.example.demo.dto.SignDetailDTO;
import com.example.demo.dto.SignListDTO;
import com.example.demo.mapper.SignConfigMapper;
import com.example.demo.mapper.StudentMapper;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

@Service
public class TeacherSignService {
    @Autowired
    private SignConfigMapper signConfigMapper;
    @Autowired
    private StudentMapper studentMapper;
    public List<SignListDTO> getSignConfigByTeacher(Integer teacherId, Integer pageSize, Integer pageNum) {
       Integer offset = (pageNum - 1) * pageSize;
       return signConfigMapper.getSignConfigByTeacher(teacherId, offset, pageSize);

    }
    public Integer getSignConfigCountByTeacher(Integer teacherId){
        return signConfigMapper.getSignConfigCountByTeacher(teacherId);
    }
    public List<SignDetailDTO> getSignDetail(Integer signId, Integer pageSize, Integer pageNum) {
        Integer offset = (pageNum - 1) * pageSize;
        return signConfigMapper.getSignDetail(signId, offset, pageSize);
    }
    public Integer getSignDetailCount(Integer signId)
    {
        return signConfigMapper.getSignDetailCount(signId);
    }
    public  String updateSignConfig(Integer id) {
        Integer result = signConfigMapper.updateSignConfig(id);
        return result > 0 ? "更新成功" : "更新失败";
    }
    public String addSignConfig(AddSignDTO addSignDTO) {
        // 直接传递 AddSignDTO 实体给 mapper
        Integer result= signConfigMapper.addSignConfig(addSignDTO);
        if(result !=1)
            return "添加失败";
        Integer signId = addSignDTO.getId();
        if (signId != null && signId > 0) {
            // 为班级中的每个学生创建签到记录
            List<Integer> studentIds = studentMapper.getStudentIdsByClassId(addSignDTO.getClassId());
            if (!studentIds.isEmpty()) {
                studentMapper.batchInsertSignRecords(studentIds, signId);
            }
            return "添加成功";
        } else {
            return "添加失败";
        }
    }



    public List<ClassIdDTO> getClasses(Integer userId) {
        return signConfigMapper.getClasses(userId);
    }

}
