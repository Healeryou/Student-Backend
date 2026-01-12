package com.example.demo.controller;

import com.example.demo.entity.User;
import com.example.demo.service.UserService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/public")
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class UserController {

    @Resource
    private UserService userService;

    // 注册接口：接收 username 字段并校验
    @PostMapping(
            value = "/register",
            produces = MediaType.APPLICATION_JSON_VALUE + ";charset=utf-8",
            consumes = MediaType.APPLICATION_JSON_VALUE
    )
    public Result register(@RequestBody User user) {
        try {
            // 新增：校验用户名不能为空
            if (user.getUsername() == null || user.getUsername().trim().isEmpty()) {
                return Result.error("用户名不能为空");
            }
            // 原有校验
            if (user.getIdCard() == null || user.getIdCard().trim().isEmpty()) {
                return Result.error("工号不能为空");
            }
            if (user.getPassword() == null || user.getPassword().trim().isEmpty()) {
                return Result.error("密码不能为空");
            }
            if (user.getRole() == null || user.getRole().trim().isEmpty()) {
                return Result.error("请选择用户角色");
            }

            boolean success = userService.register(user);
            return success ? Result.ok("注册成功") : Result.error("工号已注册");
        } catch (Exception e) {
            return Result.error("注册失败：" + e.getMessage());
        }
    }

    // 登录接口：返回用户名和角色（方便前端显示）

    @PostMapping(
            value = "/login",
            produces = MediaType.APPLICATION_JSON_VALUE + ";charset=utf-8",
            consumes = MediaType.APPLICATION_JSON_VALUE
    )
    public Result login(@RequestBody User loginUser, HttpServletRequest request) {
        try {
            if (loginUser.getIdCard() == null || loginUser.getIdCard().trim().isEmpty()) {
                return Result.error("工号不能为空");
            }
            if (loginUser.getPassword() == null || loginUser.getPassword().trim().isEmpty()) {
                return Result.error("密码不能为空");
            }

            User user = userService.login(loginUser.getIdCard(), loginUser.getPassword());
            if (user != null) {
                // 创建 session 并存储用户信息
                HttpSession session = request.getSession();
                session.setAttribute("user", user);

                // 响应中包含：工号、用户名、角色（不返回密码）
                User responseUser = new User();
                responseUser.setIdCard(user.getIdCard());
                responseUser.setUsername(user.getUsername());
                responseUser.setRole(user.getRole());

                // 返回 session ID 给前端
                Map<String, Object> responseData = new HashMap<>();
                responseData.put("user", responseUser);
                responseData.put("sessionId", session.getId());

                return Result.ok("登录成功", responseData);
            } else {
                return Result.error("工号或密码错误");
            }
        } catch (Exception e) {
            return Result.error("登录失败：" + e.getMessage());
        }
    }

    // UserController.java 中新增以下方法
    @PostMapping(
            value = "/changePassword",
            produces = MediaType.APPLICATION_JSON_VALUE + ";charset=utf-8",
            consumes = MediaType.APPLICATION_JSON_VALUE
    )
    public Result changePassword(@RequestBody Map<String, String> params) {
        try {
            // 获取请求参数
            String idCard = params.get("idCard");
            String oldPassword = params.get("oldPassword");
            String newPassword = params.get("newPassword");

            // 校验参数
            if (idCard == null || idCard.trim().isEmpty()) {
                return Result.error("用户标识不能为空");
            }
            if (oldPassword == null || oldPassword.trim().isEmpty()) {
                return Result.error("原密码不能为空");
            }
            if (newPassword == null || newPassword.trim().isEmpty()) {
                return Result.error("新密码不能为空");
            }
            if (newPassword.length() < 6) {
                return Result.error("新密码长度不能少于6位");
            }
            if (!newPassword.matches("^(?=.*[0-9])(?=.*[a-zA-Z]).{6,}$")) {
                return Result.error("新密码必须包含字母和数字");
            }

            // 调用 Service 处理修改密码逻辑
            boolean success = userService.changePassword(idCard, oldPassword, newPassword);
            return success ? Result.ok("密码修改成功") : Result.error("原密码错误或用户不存在");
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("修改密码失败：" + e.getMessage());
        }
    }
}


// 统一返回结果类（不变）
class Result {
    private int code;
    private String msg;
    private Object data;

    private Result(int code, String msg, Object data) {
        this.code = code;
        this.msg = msg;
        this.data = data;
    }

    public static Result ok(String msg, Object data) { return new Result(200, msg, data); }
    public static Result ok(String msg) { return new Result(200, msg, null); }
    public static Result error(String msg) { return new Result(500, msg, null); }

    // Getter 方法（JSON 序列化必需）
    public int getCode() { return code; }
    public String getMsg() { return msg; }
    public Object getData() { return data; }
}