package com.example.SpringBootDemo.controller;

import com.example.SpringBootDemo.common.Result;
import com.example.SpringBootDemo.dto.OrderDTO;
import com.example.SpringBootDemo.service.OrderService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/order")
public class OrderController {
    @Autowired
    private OrderService orderService;

    @GetMapping("/queryOrderById")
    public Result<OrderDTO> queryOrderById(@RequestParam Long id, HttpServletRequest request) {
        Long loginUserId = (Long) request.getAttribute("loginUserId");
        return Result.success(orderService.queryOrderById(id, loginUserId));
    }
}
