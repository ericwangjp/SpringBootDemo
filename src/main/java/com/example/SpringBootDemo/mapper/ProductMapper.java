package com.example.SpringBootDemo.mapper;

import com.example.SpringBootDemo.entity.Product;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

//@Repository mock 数据时使用
@Mapper
public interface ProductMapper {

    @Select("SELECT id, name, price, stock FROM product")
    List<Product> getProductList();

    @Select("SELECT id, name, price, stock FROM product WHERE name LIKE CONCAT('%', #{name}, '%')")
    List<Product> queryByName(@Param("name") String name);
}
