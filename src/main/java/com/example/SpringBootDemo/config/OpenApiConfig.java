package com.example.SpringBootDemo.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * 在 swagger 页面点 Try it out 直接发，会因为没带 token 返回 401。
 * 解决办法：在配置里声明一个全局 Bearer 方案，swagger 页面右上角就会出现 Authorize 按钮，
 * 贴上 Bearer <token> 后，所有请求自动带 Authorization 头。
 */
@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI apiInfo() {
        return new OpenAPI()
                .info(new Info()
                        .title("SpringBootDemo API")
                        .version("1.0.0")
                        .description("SpringBootDemo 接口文档"))
                .components(new Components()
                        .addSecuritySchemes("bearer-key", new SecurityScheme()
                                .type(SecurityScheme.Type.HTTP)
                                .scheme("bearer")
                                .bearerFormat("JWT")))
                .addSecurityItem(new SecurityRequirement()
                        .addList("bearer-key"));
    }
}
