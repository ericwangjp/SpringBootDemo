package com.example.SpringBootDemo.config;

import com.example.SpringBootDemo.interceptor.AuthInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class InterceptorConfig implements WebMvcConfigurer {

    @Autowired
    private AuthInterceptor authInterceptor;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(authInterceptor)
                .addPathPatterns("/**")
                .excludePathPatterns(
                        "/api/user/login",              //    登录（拿 token 用）
                        "/api/user/register",           //    注册
                        "/api/hello",                  //    公开测试接口
                        "/swagger-ui.html",      // 文档页入口
                        "/swagger-ui/**",        // 文档页静态资源（css/js）
                        "/v3/api-docs",          // OpenAPI JSON（Swagger UI 拉的接口）
                        "/v3/api-docs/**",       // 分组等子路径
                        "/webjars/**");          // 依赖的 webjars 资源
    }
}
