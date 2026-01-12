package com.example.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig implements WebMvcConfigurer {

    @Bean
    public CorsFilter corsFilter() {
        // 1. 配置跨域信息
        CorsConfiguration config = new CorsConfiguration();
        config.addAllowedOriginPattern("*"); // 允许所有前端域名（开发环境推荐，生产环境可指定具体域名）
        config.setAllowCredentials(true); // 允许跨域携带 Cookie（前端 axios 需配置 withCredentials: true）
        config.addAllowedMethod("*"); // 允许所有请求方法（GET/POST/PUT/DELETE/OPTIONS 等）
        config.addAllowedHeader("*"); // 允许所有请求头（如 Authorization、Content-Type 等）
        config.setMaxAge(3600L); // 预检请求缓存时间（1小时，减少预检请求次数）

        // 2. 配置跨域路径（所有接口都允许跨域）
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config); // /** 表示所有接口路径

        // 3. 返回跨域过滤器
        return new CorsFilter(source);
    }
}