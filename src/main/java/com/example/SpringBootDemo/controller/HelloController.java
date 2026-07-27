package com.example.SpringBootDemo.controller;

import com.example.SpringBootDemo.common.Result;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")   // 给这组接口统一加前缀，访问变成 /api/xxx
public class HelloController {
    /**
     * @return
     * @GetMapping("/hello") → 处理 GET 请求
     * @PostMapping("/users") → 处理 POST 请求
     * @PathVariable("id") → 取路径变量，如 /users/{id}
     * @RequestParam("name") → 取 URL 查询参数，如 /search?name=xxx
     * @RequestBody → 取请求体里的 JSON
     */

    @GetMapping("/hello")
    public Result<String> hello() {
        return Result.success("Hello World from Spring Boot 4");
    }

    // GET http://localhost:8080/api/users/1
    @GetMapping("/users/{id}")
    public Result<Map<String, Object>> getUser(@PathVariable Long id) {
        Map<String, Object> u = new HashMap<>();
        u.put("id", id);
        u.put("name", "测试用户");
        return Result.success(u);   // Spring Boot 自动转成 JSON
    }

    // POST http://localhost:8080/api/echo   请求体 {"msg":"hi"}
    @PostMapping("/echo")
    public Result<Map<String, Object>> echo(@RequestBody Map<String, Object> body) {
        return Result.success(body);  // 原样返回
    }
}
