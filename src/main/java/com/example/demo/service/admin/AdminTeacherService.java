package com.example.demo.service.admin;

import com.example.demo.common.PageResult;
import com.example.demo.dto.ClassNameDTO;

import com.example.demo.entity.Teacher;
import com.example.demo.entity.User;
import com.example.demo.mapper.ClassesMapper;
import com.example.demo.mapper.TeacherMapper;
import com.example.demo.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminTeacherService {
    @Autowired
    private ClassesMapper classesMapper;
    @Autowired
    private TeacherMapper teacherMapper;
    @Autowired
    private UserMapper userMapper;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();


    public PageResult<Teacher> getTeachersByConditions(String name, String no, String major, Integer pageNum, Integer pageSize) {
        Integer offset = (pageNum - 1) * pageSize;
        List<Teacher> list = teacherMapper.selectByAdmin(offset, pageSize,  name, no, major);

        // 查询数据列表

        // 查询总数
        int total = teacherMapper.countTeacherByAdmin(name, no, major);

        PageResult<Teacher> response = new PageResult<>(total, list);

        return response;
    }

    public String deleteteacher(Integer id) {
        // 1. 检查输入参数

        // 3. 查询学生
        Teacher teacher = teacherMapper.selectById(id);
        if (teacher == null) {
            return "教师不存在";
        }

        // 4. 检查班级ID

        String teacherNo = teacher.getTeacher_no(); // 获取学号用于删除用户


                int deleteResult = teacherMapper.deleteTeacher(id);
                int deleteUserResult = userMapper.deleteUserByID(teacherNo);
                int deleteClassResult = classesMapper.updateTeacherClasses(teacher.getId());
                if (deleteResult == 1 && deleteUserResult == 1&&deleteClassResult==1) {
                    return "删除成功";
                } else {
                    return "删除失败";
                }

    }

    public String addTeacher(String name,String no,  String major,String sex,  String title) {
        try {


            // 插入学生信息
            int teacherResult = teacherMapper.insert(no, name, sex,  major,title);

            // 在user表中添加记录
            User user = new User();
            user.setUsername(name);  // 使用学号作为用户名
            String encodedPassword = passwordEncoder.encode("123456");
            user.setPassword(encodedPassword);  // 设置加密后的密码
            user.setRole("teacher");  // 设置角色
            user.setIdCard(no);  // 根据需要设置身份证号，如果不需要可以设为空

            int userResult = userMapper.insertUser(user);



            if (teacherResult > 0 && userResult > 0 ) {
                return "添加成功";
            } else {
                return "添加失败";
            }
        } catch (Exception e) {
            return "添加过程中发生异常：" + e.getMessage();
        }
    }

    public String updateteacher(String name, String no, String sex, String major, String title, Integer id) {

            Teacher currentTeacher = teacherMapper.selectById(id);
            if (currentTeacher == null) {
                return "教师不存在";
            }
            int updateResult = teacherMapper.update(no, name,sex, major, title, id);
            if (updateResult > 0) {
                return "更新成功";
            } else {
                return "更新失败";
            }


        }
    }



