package com.example.demo.mapper;

import com.example.demo.dto.ClassInfoDTO;
import com.example.demo.dto.ClassNameDTO;
import com.example.demo.entity.ClassInfo;
import org.apache.ibatis.annotations.*;
import org.springframework.data.repository.query.Param;

import java.util.List;

@Mapper
public interface ClassesMapper {

    @Select({
            "<script>",
            "SELECT c.class_name AS className, c.grade, c.major, teacher.name AS teacher, c.count AS studentNum,c.id AS class_id",
            "FROM teacher_classes tc",
            "LEFT JOIN classes c ON tc.class_id = c.id",
            "LEFT JOIN teacher ON tc.teacher_id = teacher.id",
            "WHERE tc.teacher_id = #{teacherId}",
            "<if test='grade != null and grade != \"\"'>",
            "  AND c.grade  LIKE CONCAT('%', #{grade}, '%') ",
            "</if>",
            "<if test='major != null and major != \"\"'>",
            "  AND c.major  LIKE CONCAT('%', #{major}, '%')",
            "</if>",
            "<if test='className != null and className != \"\"'>",
            "  AND c.class_name  LIKE CONCAT('%', #{className}, '%')",
            "</if>" +
                    "ORDER BY c.id DESC ",
            "LIMIT #{offset}, #{pageSize}",
            "</script>"
    })
    @Results({
            @Result(column = "class_id", property = "class_id"),
            @Result(column = "className", property = "className"),
            @Result(column = "grade", property = "grade"),
            @Result(column = "major", property = "major"),
            @Result(column = "teacher", property = "teacher"),
            @Result(column = "studentNum", property = "studentNum")
    })
    List<ClassInfoDTO> getClassListByTeacherId(@Param("teacherId") int teacherId,
                                               @Param("offset") int offset,
                                               @Param("pageSize") int pageSize,
                                               @Param("grade") String grade,
                                               @Param("major") String major,
                                               @Param("className") String className);

    @Select("SELECT id  FROM classes  WHERE class_name = #{className}" )
    Integer getClassInfoByName(@Param("className") String className);

    @Select("SELECT c.class_name AS name  FROM teacher_classes tc LEFT JOIN classes c ON tc.class_id = c.id "+
            "WHERE tc.teacher_id = #{teacherId}")
    List<ClassNameDTO> getClassNamesByTeacherId(@Param("teacherId") int teacherId);
    @Update("UPDATE classes SET count = count + 1 WHERE id = #{classId}")
    int updateAddCount(@Param("classId") int classId);
    @Update("UPDATE classes SET count = count - 1 WHERE id = #{classId}")
    int updateSubCount(@Param("classId") int classId);
    @Insert("INSERT INTO classes (class_name, grade, major, teacher_id, count) VALUES (#{className}, #{grade}, #{major}, #{teacher_id}, 0)")
    @Options(useGeneratedKeys = true, keyProperty = "id", keyColumn = "id")
    int addClass(ClassInfo classInfo);

    @Update("UPDATE classes SET class_name = #{className}, grade = #{grade}, major = #{major}, teacher_id = #{teacher_id}, count = #{studentNum} WHERE id= #{id}")
    int updateClass(ClassInfo classInfo);
    @Delete("DELETE FROM classes WHERE id = #{id}")
    int deleteClass(@Param("id") int id);

    @Select({
            "<script>",
            "SELECT COUNT(*) FROM teacher_classes tc",
            "LEFT JOIN classes c ON tc.class_id = c.id",
            "WHERE tc.teacher_id = #{teacherId}",
            "<if test='grade != null and grade != \"\"'>",
            "  AND c.grade LIKE CONCAT('%', #{grade}, '%')",
            "</if>",
            "<if test='major != null and major != \"\"'>",
            "  AND c.major LIKE CONCAT('%', #{major}, '%')",
            "</if>",
            "<if test='className != null and className != \"\"'>",
            "  AND c.class_name LIKE CONCAT('%', #{className}, '%')",
            "</if>",
            "</script>"
    })
    int countClassesByTeacherId(@Param("teacherId") int teacherId,
                                @Param("grade") String grade,
                                @Param("major") String major,
                                @Param("className") String className);
    @Insert("INSERT INTO teacher_classes (teacher_id, class_id) VALUES ( #{teacherId}, #{classId})")
    int addTeacherClasses(
            @Param("teacherId") int teacherId,
            @Param("classId") int classId
    );
    @Delete("DELETE FROM teacher_classes WHERE teacher_id = #{teacherId} AND class_id = #{classId}")
    int deleteTeacherClasses(@Param("teacherId") Integer teacherId, @Param("classId") Integer classId);
    @Update("UPDATE teacher_classes SET teacher_id = null WHERE teacher_id =#{teacherId}")
    int updateTeacherClasses(@Param("teacherId") Integer teacherId);


    @Select({
            "<script>",
            "SELECT c.class_name AS className, c.grade, c.major, teacher.name AS teacher, c.count AS studentNum,c.id AS class_id",
            "FROM classes c ",
            "LEFT JOIN teacher ON c.teacher_id = teacher.id",
            "<where>",
            "<if test='grade != null and grade != \"\"'>",
            "  AND c.grade  LIKE CONCAT('%', #{grade}, '%') ",
            "</if>",
            "<if test='major != null and major != \"\"'>",
            "  AND c.major  LIKE CONCAT('%', #{major}, '%')",
            "</if>",
            "<if test='className != null and className != \"\"'>",
            "  AND c.class_name  LIKE CONCAT('%', #{className}, '%')",
            "</if>",
            "</where>",
            "ORDER BY c.id DESC",
            "LIMIT #{offset}, #{pageSize}",
            "</script>"
    })
    @Results({
            @Result(column = "class_id", property = "class_id"),
            @Result(column = "className", property = "className"),
            @Result(column = "grade", property = "grade"),
            @Result(column = "major", property = "major"),
            @Result(column = "teacher", property = "teacher"),
            @Result(column = "studentNum", property = "studentNum")
    })
    List<ClassInfoDTO> getClassListByAdmin(
                                               @Param("offset") int offset,
                                               @Param("pageSize") int pageSize,
                                               @Param("grade") String grade,
                                               @Param("major") String major,
                                               @Param("className") String className);


    @Select({
            "<script>",
            "SELECT COUNT(*) FROM classes c ",
            "<where>",  // 核心：用where标签替代手动加WHERE
            "  <if test='grade != null and grade != \"\"'>",
            "    AND c.grade LIKE CONCAT('%', #{grade}, '%')",
            "  </if>",
            "  <if test='major != null and major != \"\"'>",
            "    AND c.major LIKE CONCAT('%', #{major}, '%')",
            "  </if>",
            "  <if test='className != null and className != \"\"'>",
            "    AND c.class_name LIKE CONCAT('%', #{className}, '%')",
            "  </if>",
            "</where>",
            "</script>"
    })
    int countClassesByAdmin(
                                @Param("grade") String grade,
                                @Param("major") String major,
                                @Param("className") String className);
    @Select("SELECT c.class_name AS name  FROM classes c ")
    List<ClassNameDTO> getClassNamesByAdmin();
    /*获取旧的班级信息*/
    @Select("SELECT c.class_name AS className, c.grade, c.major, teacher.name AS teacher, c.count AS studentNum,c.id AS class_id " +
            "FROM classes c LEFT JOIN teacher  ON c.teacher_id = teacher.id " +
            "WHERE c.id=#{id}")
    @Results({
            @Result(column = "class_id", property = "class_id"),
            @Result(column = "className", property = "className"),
            @Result(column = "grade", property = "grade"),
            @Result(column = "major", property = "major"),
            @Result(column = "teacher", property = "teacher"),
            @Result(column = "studentNum", property = "studentNum")
    })
    ClassInfo getClassById(@Param("id") Integer id);


}
