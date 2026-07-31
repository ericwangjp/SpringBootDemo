package com.example.SpringBootDemo.interceptor;

import com.example.SpringBootDemo.common.ErrorCode;
import com.example.SpringBootDemo.exception.BusinessException;
import com.example.SpringBootDemo.util.JwtUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component   // 成为 Bean，这样里面的 @Autowired 才生效
public class AuthInterceptor implements HandlerInterceptor {
    @Autowired
    private JwtUtil jwtUtil;

    // 重写 preHandle：Controller 之前执行，返回 true 放行 / false 拦截
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        // 预检 OPTIONS 直接放行：它没有 Authorization 头，不该被拦截器拦
        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
            return true;
        }
        String token = request.getHeader("Authorization");
        if (token == null || !token.startsWith("Bearer ")) {
            throw new BusinessException(ErrorCode.UNAUTHORIZED.getCode(), "未登录或 token 缺失");
        }
        String jwtToken = token.substring(7);
        try {
            String username = jwtUtil.parseUsername(jwtToken);
            Long userId = jwtUtil.parseUserId(jwtToken);
            request.setAttribute("loginUser", username);
            request.setAttribute("loginUserId", userId);
            return true;
        } catch (Exception e) {
            throw new BusinessException(ErrorCode.UNAUTHORIZED.getCode(), "token 无效或已过期");
        }
    }
}
