package com.example.demo.service.admin;

import com.example.demo.common.PageResult;
import com.example.demo.dto.ClassInfoDTO;
import com.example.demo.dto.ClassNameDTO;
import com.example.demo.dto.StudentDTO;
import com.example.demo.entity.Student;
import com.example.demo.entity.User;
import com.example.demo.mapper.ClassesMapper;
import com.example.demo.mapper.StudentMapper;
import com.example.demo.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminStudentService {
    @Autowired
    private ClassesMapper classesMapper;
    @Autowired
    private StudentMapper studentMapper;
    @Autowired
    private UserMapper userMapper;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    public List<ClassNameDTO> getClassNamesByAdmin() {
        return classesMapper.getClassNamesByAdmin();
    }

    ;

    public PageResult<StudentDTO> getStudentsByConditions(String name, String no, String className, Integer pageNum, Integer pageSize) {
        Integer offset = (pageNum - 1) * pageSize;
        List<StudentDTO> list = studentMapper.selectByAdmin(offset, pageSize,  name, no, className);

        // 查询数据列表

        // 查询总数
        int total = studentMapper.countByAdmin(name, no, className);

        PageResult<StudentDTO> response = new PageResult<>(total, list);

        return response;
    }

    public String deleteStudent(Integer id) {
        // 1. 检查输入参数
        if (id == null) {
            return "学生ID不能为空";
        }

        // 2. 检查依赖对象
        if (studentMapper == null || classesMapper == null || userMapper == null) {
            return "系统错误：数据访问对象未初始化";
        }

        // 3. 查询学生
        Student student = studentMapper.selectById(id);
        if (student == null) {
            return "学生不存在";
        }

        // 4. 检查班级ID
        Integer classId = student.getClass_id();
        String studentNo = student.getStudent_no(); // 获取学号用于删除用户

        if (classId == null) {
            // 如果学生没有班级，只删除学生和用户记录
            try {
                int deleteResult = studentMapper.deleteStudent(id);
                int deleteUserResult = userMapper.deleteUserByID(studentNo);
                if (deleteResult == 1 && deleteUserResult == 1) {
                    return "删除成功（学生无班级）";
                } else {
                    return "删除失败";
                }
            } catch (Exception e) {
                return "删除过程中发生异常：" + e.getMessage();
            }
        }

        // 5. 执行删除学生、用户和更新班级人数
        try {
            Integer deleteResult = studentMapper.deleteStudent(id);
            Integer deleteUserResult = userMapper.deleteUserByID(studentNo);
            Integer updateResult = classesMapper.updateSubCount(classId);

            // 检查返回值
            if (deleteResult != null && deleteResult == 1 &&
                    deleteUserResult != null && deleteUserResult == 1 &&
                    updateResult != null && updateResult == 1) {
                return "删除成功";
            } else {
                return "删除失败（操作未完全成功）";
            }
        } catch (Exception e) {
            return "删除过程中发生异常：" + e.getMessage();
        }
    }

    public String addStudent(String name, String no, String className, String gender, String phone, String email) {
        try {
            Integer classId = classesMapper.getClassInfoByName(className);

            // 插入学生信息
            int studentResult = studentMapper.insert(name, no, gender, phone, email, classId);

            // 在user表中添加记录
            User user = new User();
            user.setUsername(name);  // 使用学号作为用户名
            String encodedPassword = passwordEncoder.encode("123456");
            user.setPassword(encodedPassword);  // 设置加密后的密码
            user.setRole("student");  // 设置角色
            user.setIdCard(no);  // 根据需要设置身份证号，如果不需要可以设为空

            int userResult = userMapper.insertUser(user);

            // 更新班级人数
            int classResult = classesMapper.updateAddCount(classId);

            if (studentResult > 0 && userResult > 0 && classResult > 0) {
                return "添加成功";
            } else {
                return "添加失败";
            }
        } catch (Exception e) {
            return "添加过程中发生异常：" + e.getMessage();
        }
    }

    public String updateStudent(String name, String no, String className, String gender, String phone, String email, Integer id) {
        try {
            // 获取新的班级ID
            Integer newClassId = classesMapper.getClassInfoByName(className);

            // 获取学生当前信息（用于比较班级是否变更）
            Student currentStudent = studentMapper.selectById(id);
            if (currentStudent == null) {
                return "学生不存在";
            }

            Integer oldClassId = currentStudent.getClass_id();


            // 更新学生信息
            int updateResult = studentMapper.update(name, no, gender, phone, email, id, newClassId);

            if (updateResult > 0) {
                // 如果班级发生变化，需要更新班级人数统计
                if (oldClassId != null && !oldClassId.equals(newClassId)) {
                    // 减少旧班级人数
                    classesMapper.updateSubCount(oldClassId);
                    // 增加新班级人数（如果新班级存在）
                    if (newClassId != null) {
                        classesMapper.updateAddCount(newClassId);
                    }
                } else if (oldClassId == null && newClassId != null) {
                    // 学生原先没有班级，现在分配了班级
                    classesMapper.updateAddCount(newClassId);
                } else if (oldClassId != null && newClassId == null) {
                    // 学生原先有班级，现在取消了班级
                    classesMapper.updateSubCount(oldClassId);
                }

                // 更新用户表信息（如果学号发生变化）


                return "修改成功";
            } else {
                return "修改失败";
            }
        } catch (Exception e) {
            return "修改过程中发生异常：" + e.getMessage();
        }
    }

}
