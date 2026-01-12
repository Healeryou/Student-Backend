package com.example.demo.entity;

public class User {
    private String idCard;   // 身份证号（登录用，唯一）
    private String username; // 新增：用户名（昵称/姓名）
    private String password; // 密码
    private String role;     // 角色


    // 所有字段的 Getter + Setter（必须包含 username）
    public String getIdCard() { return idCard; }
    public void setIdCard(String idCard) { this.idCard = idCard; }

    // username 的 Getter/Setter（核心新增）
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
}