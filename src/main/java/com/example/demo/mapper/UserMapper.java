package com.example.demo.mapper;

import com.example.demo.entity.User;
import org.apache.ibatis.annotations.*;

@Mapper
public interface UserMapper {
    // 根据身份证号查询（包含 username 字段，登录用）
    @Select("SELECT * FROM user WHERE ID_card = #{idCard}")
    User selectByIdCard(String idCard);

    // 注册插入：新增 username 字段存储（字段顺序与数据库一致）
    @Insert("INSERT INTO user (ID_card, username, password, role) " +
            "VALUES (#{idCard}, #{username}, #{password}, #{role})")
    int insertUser(User user);

    // UserMapper.java 中新增以下方法
    /**
     * 根据身份证号更新密码
     */
    @Update("UPDATE `user` SET `password` = #{encodedNewPassword} WHERE `ID_card` = #{idCard}")
    int updatePasswordByIdCard(@Param("idCard") String idCard, @Param("encodedNewPassword") String encodedNewPassword);

    @Delete("DELETE FROM user WHERE ID_card = #{idCard}")
    int deleteUserByID(String idCard);
}