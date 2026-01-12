package com.example.demo.common;

import lombok.Data;

/**
 * 全局统一返回结果
 */
@Data
public class Result<T> {
    private Integer code; // 响应码（200成功，500失败，401未登录，403无权限）
    private String msg;   // 响应信息
    private T data;       // 响应数据

    // 保留无参构造方法
    public Result() {
    }

    // 添加三参数构造方法
    public Result(Integer code, String msg, T data) {
        this.code = code;
        this.msg = msg;
        this.data = data;
    }

    // 成功响应（无数据）
    public static <T> Result<T> success() {
        return new Result<>(200, "操作成功", null);
    }

    // 成功响应（带数据）
    public static <T> Result<T> success(T data) {
        return new Result<>(200, "操作成功", data);
    }

    // 成功响应（自定义信息+数据）
    public static <T> Result<T> success(String msg, T data) {
        return new Result<>(200, msg, data);
    }

    // 失败响应（自定义信息）
    public static <T> Result<T> error(String msg) {
        return new Result<>(500, msg, null);
    }

    // 未登录响应
    public static <T> Result<T> unAuth() {
        return new Result<>(401, "请先登录", null);
    }

    // 无权限响应
    public static <T> Result<T> forbidden() {
        return new Result<>(403, "无权限访问", null);
    }
}
