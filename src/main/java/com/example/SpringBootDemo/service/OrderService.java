package com.example.SpringBootDemo.service;

import com.example.SpringBootDemo.common.ErrorCode;
import com.example.SpringBootDemo.dto.OrderDTO;
import com.example.SpringBootDemo.entity.Order;
import com.example.SpringBootDemo.exception.BusinessException;
import com.example.SpringBootDemo.mapper.OrderMapper;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    @Autowired
    private OrderMapper orderMapper;

    public OrderDTO queryOrderById(Long id, Long loginUserId) {
        Order order = orderMapper.selectByIdAndOwner(id, loginUserId);
        if (order == null) {
            throw new BusinessException(ErrorCode.NOT_FOUND.getCode(), "订单不存在");
        }

        OrderDTO dto = new OrderDTO();
        BeanUtils.copyProperties(order, dto);
        return dto;
    }
}