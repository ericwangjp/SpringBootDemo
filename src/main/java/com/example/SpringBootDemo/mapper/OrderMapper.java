package com.example.SpringBootDemo.mapper;

import com.example.SpringBootDemo.entity.Order;
import org.apache.ibatis.annotations.*;

@Mapper
public interface OrderMapper {

    @Select("SELECT * FROM `order` WHERE id = #{orderId} AND user_id = #{userId}")
    Order selectByIdAndOwner(@Param("orderId") Long orderId, @Param("userId") Long userId);
}