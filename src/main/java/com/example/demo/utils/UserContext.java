package com.example.demo.utils;

import com.example.demo.entity.User;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpServletRequest;

/**
 * 用户上下文工具类
 */
public class UserContext {

    // 假设用户信息存储在请求头中的键名
    private static final String USER_ID_HEADER = "X-User-Id";
    // 或者假设用户信息存储在Session中的键名
    private static final String USER_ID_SESSION = "currentUserId";

    /**
     * 获取当前用户的身份证号/学号
     */
    public static String getCurrentIdCard() {
        HttpServletRequest request = getCurrentRequest();
        if (request != null) {
            // 方式1: 从请求头获取
            String userId = request.getHeader(USER_ID_HEADER);
            if (userId != null) {
                return userId;
            }

            // 方式2: 从Session获取
            // 方式2: 从Session获取
            Object sessionUser = request.getSession().getAttribute(USER_ID_SESSION);
            if (sessionUser != null && sessionUser instanceof User) {
                return ((User) sessionUser).getIdCard(); // 获取用户ID
            }

        }
        return null;
    }

    /**
     * 获取当前HttpServletRequest对象
     */
    private static HttpServletRequest getCurrentRequest() {
        ServletRequestAttributes attributes =
                (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        return attributes != null ? attributes.getRequest() : null;
    }
}
