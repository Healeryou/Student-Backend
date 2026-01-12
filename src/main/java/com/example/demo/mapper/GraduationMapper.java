package com.example.demo.mapper;

import com.example.demo.dto.AdminGraDTO;
import com.example.demo.dto.GraduationDTO;
import org.apache.ibatis.annotations.*;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface GraduationMapper {
    @Select("SELECT COUNT(*) FROM graduation_destination WHERE student_id=#{studentId}")
    @Options(flushCache = Options.FlushCachePolicy.TRUE)
    int checkSubmitted(@Param("studentId") int studentId);

    @Select("SELECT id, name, stu_no, className, major, graduation_year, destination_type, company_name, position,school_name, major_name, degree, companyCity, companyType, reason,status,approveTime,submitTime,comment,student_id FROM graduation_destination WHERE student_id=#{studentId}")
    GraduationDTO getInfo(@Param("studentId") int studentId);


    // 提交数据
    @Insert("INSERT INTO graduation_destination(student_id, name, stu_no, className, major, graduation_year, destination_type, company_name, position,school_name, major_name, degree, companyCity, companyType, reason, comment, status, submitTime, approveTime,email) " +
            "VALUES(#{studentId}, #{name}, #{stuNo}, #{className}, #{major}, #{graduationYear}, #{destinationType}, #{companyName}, #{position},#{schoolName}, #{majorName}, #{degree}, #{companyCity}, #{companyType}, #{reason}, #{comment}, #{status}, #{submitTime}, #{approveTime},#{email})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insertGraduationInfo(GraduationDTO graduationDTO);

    // 更新数据
    @Update("UPDATE graduation_destination SET name=#{name}, stu_no=#{stuNo}, className=#{className}, major=#{major}, graduation_year=#{graduationYear}, destination_type=#{destinationType}, company_name=#{companyName},position=#{position}, school_name=#{schoolName}, major_name=#{majorName}, degree=#{degree}, companyCity=#{companyCity}, " +
            "companyType=#{companyType}, reason=#{reason}, comment=#{comment}, status=#{status}, submitTime=#{submitTime}, approveTime=#{approveTime},email=#{email} WHERE student_id=#{studentId}")
    int updateGraduationInfo(GraduationDTO graduationDTO);

    @Select({
            "<script>",
            "SELECT id, name, stu_no, className, major, destination_type,status, submitTime FROM graduation_destination",
            "<where>",
            "  <if test='name != null and name != \"\"'>",
            "    AND name LIKE CONCAT('%', #{name}, '%')",
            "  </if>",
            "  <if test='stuNo != null and stuNo != \"\"'>",
            "    AND stu_no LIKE CONCAT('%', #{stuNo}, '%')",
            "  </if>",
            "  <if test='className != null and className != \"\"'>",
            "    AND className LIKE CONCAT('%', #{className}, '%')",
            "  </if>",
            "  <if test='major != null and major != \"\"'>",
            "    AND major LIKE CONCAT('%', #{major}, '%')",
            "  </if>",
            "  <if test='status != null and status != \"\"'>",
            "    AND status = #{status}",
            "  </if>",
            "  <if test='destinationType != null and destinationType != \"\"'>",
            "    AND destination_type = #{destinationType}",
            "  </if>",
            "</where>",
            "ORDER BY id DESC",
            "LIMIT #{offset}, #{pageSize}",
            "</script>"
    })
    @Results({
            @Result(property = "id", column = "id"),
            @Result(property = "name", column = "name"),
            @Result(property = "studentId", column = "stu_no"),
            @Result(property = "className", column = "className"),
            @Result(property = "major", column = "major"),
            @Result(property = "directionType", column = "destination_type"),
            @Result(property = "status", column = "status"),
            @Result(property = "submitTime", column = "submitTime")
    })
    List<AdminGraDTO> getGraduationList(@Param("name") String name,
                                        @Param("stuNo") String stuNo,
                                        @Param("className") String className,
                                        @Param("major") String major,
                                        @Param("status") String status,
                                        @Param("destinationType") String destinationType,
                                        @Param("pageNum") Integer offset,
                                        @Param("pageSize") Integer pageSize);

    @Select({
            "<script>",
            "SELECT COUNT(*) FROM graduation_destination",
            "<where>",
            "  <if test='name != null and name != \"\"'>",
            "    AND name LIKE CONCAT('%', #{name}, '%')",
            "  </if>",
            "  <if test='stuNo != null and stuNo != \"\"'>",
            "    AND stu_no LIKE CONCAT('%', #{stuNo}, '%')",
            "  </if>",
            "  <if test='className != null and className != \"\"'>",
            "    AND className LIKE CONCAT('%', #{className}, '%')",
            "  </if>",
            "  <if test='major != null and major != \"\"'>",
            "    AND major LIKE CONCAT('%', #{major}, '%')",
            "  </if>",
            "  <if test='status != null and status != \"\"'>",
            "    AND status = #{status}",
            "  </if>",
            "  <if test='destinationType != null and destinationType != \"\"'>",
            "    AND destination_type = #{destinationType}",
            "  </if>",
            "</where>",
            "</script>"
    })
    int getGraduationCount(@Param("name") String name,
                           @Param("stuNo") String stuNo,
                           @Param("className") String className,
                           @Param("major") String major,
                           @Param("status") String status,
                           @Param("destinationType") String destinationType);


    @Select({
            "<script>",
            "SELECT status, COUNT(*) as count FROM graduation_destination",
            "GROUP BY status",
            "</script>"
    })
    List<Map<String, Object>> getStatusCountGroupedByStatus();

    @Select({
            "<script>",
            "SELECT id, name, stu_no, className, major, graduation_year, destination_type, company_name, position,school_name, " +
                    "major_name, degree, companyCity, companyType, reason,status,approveTime,submitTime,comment,student_id " +
                    "FROM graduation_destination",
            "WHERE id = #{id}",
            "</script>"
    })
    @Results({
            @Result(property = "id", column = "id"),
            @Result(property = "name", column = "name"),
            @Result(property = "stuNo", column = "stu_no"),
            @Result(property = "className", column = "className"),
            @Result(property = "major", column = "major"),
            @Result(property = "graduationYear", column = "graduation_year"),
            @Result(property = "destinationType", column = "destination_type"),
            @Result(property = "companyName", column = "company_name"),
            @Result(property = "position", column = "position"),
            @Result(property = "schoolName", column = "school_name"),
            @Result(property = "majorName", column = "major_name"),
            @Result(property = "degree", column = "degree"),
            @Result(property = "companyCity", column = "companyCity"),
            @Result(property = "companyType", column = "companyType"),
            @Result(property = "reason", column = "reason"),
            @Result(property = "status", column = "status"),
            @Result(property = "comment", column = "comment"),
            @Result(property = "submitTime", column = "submitTime"),
            @Result(property = "approveTime", column = "approveTime"),
            @Result(property = "studentId", column = "student_id")

    })
    GraduationDTO getGraduationDetail(
            @Param("id") Integer id
    );


    @Update({
            "<script>",
            "UPDATE graduation_destination",
            "SET status = 'rejected',comment=#{comment} ",
            "WHERE id = #{id}",
            "</script>"
    })
    int rejectGraduation(@Param("id") Integer id, @Param("comment") String comment);

    @Update({
            "<script>",
            "UPDATE graduation_destination",
            "SET status = 'approved' ",
            "WHERE id = #{id}",
            "</script>"
    })
    int approveGraduation(@Param("id") Integer id);

    @Select("SELECT graduation_year FROM graduation_destination")
    List<Integer> getGrades();



    @Select({
            "<script>",
            "SELECT COUNT(*) FROM graduation_destination gd",

            "<where>",
            "  <if test='major != null and major != \"\"'>",
            "    AND gd.major = #{major}",
            "  </if>",
            "  <if test='grade != null and grade != \"\"'>",
            "    AND gd.graduation_year = #{grade}",
            "  </if>",
            "</where>",
            "</script>"
    })
    int getTotalGraduatesByConditions(@Param("major") String major, @Param("grade") Integer grade);

    @Select({
            "<script>",
            "SELECT COUNT(*) FROM graduation_destination gd",

            "WHERE graduation_year = #{grade}-1",
            "<if test='major != null and major != \"\"'>",
            "  AND gd.major = #{major}",
            "  </if>",
            "</script>"
    })
    int getLastYearTotalGraduatesByConditions(@Param("major") String major, @Param("grade") Integer grade);

    @Select({
            "<script>",
            "SELECT COUNT(*) FROM graduation_destination gd",
            "WHERE gd.destination_type = #{destinationType}",
            "<if test='major != null and major != \"\"'>",
            "  AND gd.major = #{major}",
            "  </if>",
            "  <if test='grade != null and grade != \"\"'>",
            "    AND gd.graduation_year = #{grade}",
            "  </if>",
            "</script>"
    })
    int getCountByDestinationTypeAndConditions(@Param("destinationType") String destinationType,
                                               @Param("major") String major,
                                               @Param("grade") Integer grade);

    @Select({
            "<script>",
            "SELECT COUNT(*) FROM graduation_destination gd",

            "WHERE gd.destination_type = #{destinationType} AND graduation_year = #{grade}-1",
            "<if test='major != null and major != \"\"'>",
            "  AND gd.major = #{major}",
            "  </if>",
            "</script>"
    })
    int getLastYearCountByDestinationTypeAndConditions(@Param("destinationType") String destinationType,
                                                       @Param("major") String major,
                                                       @Param("grade") Integer grade);

    @Select({
            "<script>",
            "SELECT COUNT(*) FROM graduation_destination gd",

            "WHERE gd.graduation_year = #{year}",
            "<if test='major != null and major != \"\"'>",
            "  AND gd.major = #{major}",
            "  </if>",

            "</script>"
    })
    int getGraduatesCountByYearAndConditions(@Param("year") int year,
                                             @Param("major") String major);

    @Select({
            "<script>",
            "SELECT COUNT(*) FROM graduation_destination gd",

            "WHERE gd.graduation_year = #{year} AND gd.destination_type = 'employment'",
            "<if test='major != null and major != \"\"'>",
            "  AND gd.major = #{major}",
            "  </if>",

            "</script>"
    })
    int getEmployedCountByYearAndConditions(@Param("year") int year,
                                            @Param("major") String major);

    @Select("SELECT * FROM graduation_destination WHERE graduation_year=#{year}")
    @Results({
            @Result(property = "id", column = "id"),
            @Result(property = "name", column = "name"),
            @Result(property = "stuNo", column = "stu_no"),
            @Result(property = "className", column = "className"),
            @Result(property = "major", column = "major"),
            @Result(property = "graduationYear", column = "graduation_year"),
            @Result(property = "destinationType", column = "destination_type"),
            @Result(property = "companyName", column = "company_name"),
            @Result(property = "position", column = "position"),
            @Result(property = "schoolName", column = "school_name"),
            @Result(property = "majorName", column = "major_name"),
            @Result(property = "degree", column = "degree"),
            @Result(property = "companyCity", column = "companyCity"),
            @Result(property = "companyType", column = "companyType"),
            @Result(property = "reason", column = "reason"),
            @Result(property = "comment", column = "comment"),
            @Result(property = "status", column = "status"),
            @Result(property = "submitTime", column = "submitTime"),
            @Result(property = "approveTime", column = "approveTime"),
            @Result(property = "studentId", column = "student_id"),
            @Result(property = "email", column = "email")
    })
    List<GraduationDTO> findStudentsByGraduationYear(@Param("year") int year);
}

