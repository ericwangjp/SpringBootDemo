package com.example.SpringBootDemo.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
//        WebMvcConfigurer.super.addCorsMappings(registry);
        registry.addMapping("/**")       // 对所有接口路径生效
                .allowedOriginPatterns("*")         // 允许的来源（* = 全部；生产应写具体前端域名）
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")  // 允许的方法，必须含 OPTIONS！
                .allowedHeaders("*")                // 允许的请求头，* 含 Authorization
                .allowCredentials(true)             // 允许带 Cookie/凭证
                .maxAge(3600);                      // 预检请求缓存 1 小时，减少重复预检

    }

}
