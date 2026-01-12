package com.example.demo.mapper;

import com.example.demo.entity.Student;
import com.example.demo.entity.Teacher;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper

public interface TeacherMapper {

    /**
     * 根据工号查询学生信息
     */
    @Select("SELECT * FROM teacher WHERE teacher_no = #{idCard}")
    @Results({
            @Result(column = "id", property = "id"),
            @Result(column = "teacher_no", property = "teacher_no"),
            @Result(column = "name", property = "name"),
            @Result(column = "sex", property = "sex"),
            @Result(column = "major", property = "major"),
            @Result(column = "title", property = "title")
    })
    Teacher selectByIdCard(@Param("idCard") String idCard);
    @Select("SELECT * FROM teacher WHERE id = #{id}")
    @Results({
            @Result(column = "id", property = "id"),
            @Result(column = "teacher_no", property = "teacher_no"),
            @Result(column = "name", property = "name"),
            @Result(column = "sex", property = "sex"),
            @Result(column = "major", property = "major"),
            @Result(column = "title", property = "title")
    })
    Teacher selectById(@Param("id") Integer id);
    @Select("SELECT id FROM teacher WHERE name=#{teacher}")
    Integer selectByName(@Param("teacher") String teacher);

    @Select({
            "<script>",
            "SELECT * FROM teacher",
            "<where>",
            "  <if test='name != null and name != \"\"'>",
            "    AND name LIKE CONCAT('%', #{name}, '%')",
            "  </if>",
            "  <if test='no != null and no != \"\"'>",
            "    AND teacher_no LIKE CONCAT('%', #{no}, '%')",
            "  </if>",
            "  <if test='major != null and major != \"\"'>",
            "    AND major LIKE CONCAT('%', #{major}, '%')",
            "  </if>",
            "</where>",
            "ORDER BY id DESC",
            "LIMIT #{offset}, #{pageSize}",
            "</script>"
    })
    @Results({
            @Result(column = "id", property = "id"),
            @Result(column = "teacher_no", property = "teacher_no"),
            @Result(column = "name", property = "name"),
            @Result(column = "sex", property = "sex"),
            @Result(column = "major", property = "major"),
            @Result(column = "title", property = "title")
    })
    List<Teacher> selectByAdmin(
            @Param("offset") Integer offset,
            @Param("pageSize") Integer pageSize,
            @Param("name") String name,
            @Param("no") String no,
            @Param("major") String major
    );

    @Select({
            "<script>",
            "SELECT COUNT(*) FROM teacher",
            "<where>",
            "  <if test='name != null and name != \"\"'>",
            "    AND name LIKE CONCAT('%', #{name}, '%')",
            "  </if>",
            "  <if test='no != null and no != \"\"'>",
            "    AND teacher_no LIKE CONCAT('%', #{no}, '%')",
            "  </if>",
            "  <if test='major != null and major != \"\"'>",
            "    AND major LIKE CONCAT('%', #{major}, '%')",
            "  </if>",
            "</where>",
            "</script>"
    })
    int countTeacherByAdmin(
            @Param("name") String name,
            @Param("no") String no,
            @Param("major") String major
    );
    @Delete("DELETE FROM teacher WHERE id = #{id}")
    int deleteTeacher(@Param("id") Integer id);

    @Insert("INSERT INTO teacher (teacher_no, name, sex, major, title) VALUES (#{teacher_no}, #{name}, #{sex}, #{major}, #{title})")
    int insert(
            @Param("teacher_no") String teacher_no,
            @Param("name") String name,
            @Param("sex") String sex,
            @Param("major") String major,
            @Param("title") String title
    );
    @Update("UPDATE teacher SET teacher_no = #{teacher_no}, name = #{name}, sex = #{sex}, major = #{major}, title = #{title} WHERE id = #{id}")
    int update(
            @Param("teacher_no") String teacher_no,
            @Param("name") String name,
            @Param("sex") String sex,
            @Param("major") String major,
            @Param("title") String title,
            @Param("id") Integer id
    );
}