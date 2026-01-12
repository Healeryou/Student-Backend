package com.example.demo.mapper;

import com.example.demo.dto.StudentDTO;
import com.example.demo.entity.Student;
import org.apache.ibatis.annotations.*;

import java.util.List;
@Mapper

public interface StudentMapper {

    /**
     * 根据工号查询学生信息
     */
    @Select("SELECT * FROM student WHERE student_no = #{idCard}")
    @Results({
            @Result(column = "id", property = "id"),
            @Result(column = "student_no", property = "student_no"),
            @Result(column = "student_name", property = "student_name"),
            @Result(column = "sex", property = "sex"),
            @Result(column = "class_id", property = "class_id"),  // 明确映射class_id
            @Result(column = "email", property = "email"),
            @Result(column = "phone", property = "phone")

    })
    Student selectByIdCard(@Param("idCard") String idCard);
    @Select("SELECT * FROM student WHERE id = #{id}")
    @Results({
            @Result(column = "id", property = "id"),
            @Result(column = "student_no", property = "student_no"),
            @Result(column = "student_name", property = "student_name"),
            @Result(column = "sex", property = "sex"),
            @Result(column = "class_id", property = "class_id"),  // 明确映射class_id
            @Result(column = "email", property = "email"),
            @Result(column = "phone", property = "phone")
    })
    Student selectById(@Param("id") Integer id);

    /**
     * 根据教师ID分页查询学生列表（教师视角）
     */
    @Select({
            "<script>",
            "SELECT s.student_no, s.student_name,s.sex,c.class_name as class_name,s.phone,s.email,s.id FROM student s",

            "LEFT JOIN classes c ON s.class_id = c.id",
            "LEFT JOIN teacher_classes tc ON c.id = tc.class_id",
            "WHERE tc.teacher_id = #{teacherId}",
            "<if test='studentName != null and studentName != \"\"'>",
            "  AND s.student_name LIKE CONCAT('%', #{studentName}, '%')",
            "</if>",
            "<if test='studentNo != null and studentNo != \"\"'>",
            "  AND s.student_no LIKE CONCAT('%', #{studentNo}, '%')",
            "</if>",
            "<if test='className != null and className != \"\"'>",
            "  AND c.class_name = #{className}",
            "</if>",
            "LIMIT #{offset}, #{pageSize}",
            "</script>"
    })
    @Results({
            @Result(column = "id", property = "id"),
            @Result(column = "student_no", property = "no"),
            @Result(column = "student_name", property = "name"),
            @Result(column = "sex", property = "gender"),
            @Result(column = "phone", property = "phone"),
            @Result(column = "email", property = "email"),
            @Result(column = "class_name", property = "className")
    })
    List<StudentDTO> selectByTeacher(
            @Param("offset") int offset,
            @Param("pageSize") int pageSize,
            @Param("teacherId") Integer teacherId,
            @Param("studentName") String studentName,
            @Param("studentNo") String studentNo,
            @Param("className") String className
    );

    /**
     * 统计符合条件的学生总数
     */
    @Select({
            "<script>",
            "SELECT COUNT(1) FROM student s",

            "LEFT JOIN classes c ON s.class_id = c.id",
            "LEFT JOIN teacher_classes tc ON c.id = tc.class_id",
            "WHERE tc.teacher_id = #{teacherId}",
            "<if test='studentName != null and studentName != \"\"'>",
            "  AND s.student_name LIKE CONCAT('%', #{studentName}, '%')",
            "</if>",
            "<if test='studentNo != null and studentNo != \"\"'>",
            "  AND s.student_no = #{studentNo}",
            "</if>",
            "<if test='className != null and className != \"\"'>",
            "  AND c.class_name = #{className}",
            "</if>",
            "</script>"
    })
    int countByTeacher(
            @Param("teacherId") Integer teacherId,
            @Param("studentName") String studentName,
            @Param("studentNo") String studentNo,
            @Param("className") String className
    );

    @Delete("DELETE FROM student WHERE id = #{id}")
    int deleteStudent(@Param("id") Integer id);

    @Insert("INSERT INTO student(student_no, student_name, sex, phone, email,class_id) VALUES(#{studentNo}, #{studentName}, #{gender}, #{phone}, #{email},#{classId})")
    int insert(

            @Param("studentName") String studentName,
            @Param("studentNo") String studentNo,
            @Param("gender") String gender,
            @Param("phone") String phone,
            @Param("email") String email,
            @Param("classId") Integer classId
    );
    @Update("UPDATE student SET student_name = #{studentName},sex = #{gender}, phone = #{phone}, email = #{email}, class_id = #{classId},student_no = #{studentNo} WHERE id=#{id}")
    int update(
            @Param("studentName") String studentName,
            @Param("studentNo") String studentNo,
            @Param("gender") String gender,
            @Param("phone") String phone,
            @Param("email") String email,
            @Param("id") Integer id,
            @Param("classId") Integer classId

    );
    @Select({
            "<script>",
            "SELECT s.student_no, s.student_name,s.sex,c.class_name as class_name,s.phone,s.email,s.id FROM student s",

            "LEFT JOIN classes c ON s.class_id = c.id",
            "<where>",
            "<if test='studentName != null and studentName != \"\"'>",
            "  AND s.student_name LIKE CONCAT('%', #{studentName}, '%')",
            "</if>",
            "<if test='studentNo != null and studentNo != \"\"'>",
            "  AND s.student_no LIKE CONCAT('%', #{studentNo}, '%')",
            "</if>",
            "<if test='className != null and className != \"\"'>",
            "  AND c.class_name = #{className}",
            "</if>",
            "</where>",
            "LIMIT #{offset}, #{pageSize}",
            "</script>"
    })
    @Results({
            @Result(column = "id", property = "id"),
            @Result(column = "student_no", property = "no"),
            @Result(column = "student_name", property = "name"),
            @Result(column = "sex", property = "gender"),
            @Result(column = "phone", property = "phone"),
            @Result(column = "email", property = "email"),
            @Result(column = "class_name", property = "className")
    })
    List<StudentDTO> selectByAdmin(
            @Param("offset") int offset,
            @Param("pageSize") int pageSize,
            @Param("studentName") String studentName,
            @Param("studentNo") String studentNo,
            @Param("className") String className
    );
    @Select({
            "<script>",
            "SELECT COUNT(1) FROM student s",
            "LEFT JOIN classes c ON s.class_id = c.id",
            "<where>",
            "<if test='studentName != null and studentName != \"\"'>",
            "  AND s.student_name LIKE CONCAT('%', #{studentName}, '%')",
            "</if>",
            "<if test='studentNo != null and studentNo != \"\"'>",
            "  AND s.student_no = #{studentNo}",
            "</if>",
            "<if test='className != null and className != \"\"'>",
            "  AND c.class_name = #{className}",
            "</if>",
            "</where>",
            "</script>"
    })
    int countByAdmin(

            @Param("studentName") String studentName,
            @Param("studentNo") String studentNo,
            @Param("className") String className
    );
    @Select("SELECT id FROM student WHERE class_id = #{classId}")
    List<Integer> getStudentIdsByClassId(@Param("classId") Integer classId);

    @Insert("<script>" +
            "INSERT INTO sign_record (student_id, sign_id, status) VALUES " +
            "<foreach collection='studentIds' item='studentId' separator=','>" +
            "(#{studentId}, #{signId}, 'absent')" +
            "</foreach>" +
            "</script>")
    void batchInsertSignRecords(@Param("studentIds") List<Integer> studentIds,
                                @Param("signId") Integer signId);


}