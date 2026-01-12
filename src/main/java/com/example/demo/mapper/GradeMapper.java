package com.example.demo.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.springframework.data.repository.query.Param;

import java.util.List;

@Mapper
public interface GradeMapper {
    @Select("SELECT grade FROM teacher_classes tc LEFT JOIN classes c ON tc.class_id=c.id " +
            "WHERE tc.teacher_id=#{teacherId}")
    List<String> getGradeByTeacherId(@Param("teacherId") int teacherId);
    @Select("SELECT major FROM teacher_classes tc LEFT JOIN classes c ON tc.class_id=c.id " +
            "WHERE tc.teacher_id=#{teacherId}")
    List<String> getMajorByTeacherId(@Param("teacherId") int teacherId);
    // Changed method name to getMajorByTeacherId
    @Select("SELECT grade FROM  classes" )
    List<String> getGradeByAdmin();
    @Select("SELECT major FROM  classes")
    List<String> getMajorByAdmin();

}
