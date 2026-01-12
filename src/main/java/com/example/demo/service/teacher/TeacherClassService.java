package com.example.demo.service.teacher;

import com.example.demo.common.PageResult;
import com.example.demo.dto.ClassInfoDTO;
import com.example.demo.dto.StudentDTO;
import com.example.demo.entity.ClassInfo;
import com.example.demo.mapper.ClassesMapper;
import com.example.demo.mapper.TeacherMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo.mapper.GradeMapper;

import java.util.List;

@Service
public class TeacherClassService {
    @Autowired
    private  GradeMapper gradeMapper;
   @Autowired
   private ClassesMapper classesMapper;
   @Autowired
   private TeacherMapper teacherMapper;


    public List<String> getGrades(Integer teacherId){
        return gradeMapper.getGradeByTeacherId(teacherId);
    }
    public List<String> getMajors(Integer teacherId){
        return gradeMapper.getMajorByTeacherId(teacherId);
    }
    public PageResult<ClassInfoDTO> getClassListByTeacherId(Integer teacherId, Integer pageNum, Integer pageSize, String grade, String major,String className){

        Integer offset = (pageNum - 1) * pageSize;
        List<ClassInfoDTO> list = classesMapper.getClassListByTeacherId(teacherId, offset, pageSize, grade, major,className);

        // 查询数据列表

        // 查询总数
        int total = classesMapper.countClassesByTeacherId(teacherId, grade, major, className);

        PageResult<ClassInfoDTO> response = new PageResult<>(total, list);

        return response;
    }
    public String deleteClass(Integer classId){

        int result = classesMapper.deleteClass(classId);
        if(result > 0){
            return "删除成功";
        }
        return "删除失败";
    }
    public Integer addClass(ClassInfoDTO classInfoDTO) {
        Integer teacher_id = teacherMapper.selectByName(classInfoDTO.getTeacher());
        ClassInfo classInfo = new ClassInfo();
        classInfo.setClassName(classInfoDTO.getClassName());
        classInfo.setGrade(classInfoDTO.getGrade());
        classInfo.setMajor(classInfoDTO.getMajor());
        classInfo.setTeacher_id(teacher_id);
        classInfo.setStudentNum(classInfoDTO.getStudentNum());
        classesMapper.addClass(classInfo);
        Integer generatedId = classInfo.getId();
        classesMapper.addTeacherClasses(teacher_id,generatedId);
        return generatedId;

    }
    public String updateClass(ClassInfoDTO classInfoDTO){
        Integer teacher_id = teacherMapper.selectByName(classInfoDTO.getTeacher());
        ClassInfo classInfo = new ClassInfo();
        classInfo.setClassName(classInfoDTO.getClassName());
        classInfo.setGrade(classInfoDTO.getGrade());
        classInfo.setMajor(classInfoDTO.getMajor());
        classInfo.setTeacher_id(teacher_id);
        classInfo.setStudentNum(classInfoDTO.getStudentNum());
        classInfo.setId(classInfoDTO.getClass_id());

        // 获取原始班级信息，检查老师是否变更
        ClassInfo originalClass = classesMapper.getClassById(classInfoDTO.getClass_id());

        int result = classesMapper.updateClass(classInfo);

        if(result > 0){
            // 如果老师变更，需要更新 teacher_classes 表
            if(originalClass != null && !originalClass.getTeacher_id().equals(teacher_id)) {
                // 删除旧的老师-班级关联
                classesMapper.deleteTeacherClasses(originalClass.getTeacher_id(), classInfoDTO.getClass_id());
                // 添加新的老师-班级关联
                classesMapper.addTeacherClasses(teacher_id, classInfoDTO.getClass_id());
            }
            return "修改成功";
        }
        return "修改失败";
    }

}
