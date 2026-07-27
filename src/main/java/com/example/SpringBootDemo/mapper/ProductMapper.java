package com.example.SpringBootDemo.mapper;

import com.example.SpringBootDemo.entity.Product;
import org.apache.ibatis.annotations.*;

import java.util.List;

//@Repository mock 数据时使用
@Mapper
public interface ProductMapper {

    @Select("SELECT id, name, price, stock, user_id FROM product")
    List<Product> getProductList();

    @Select("SELECT id, name, price, stock, user_id FROM product WHERE name LIKE CONCAT('%', #{name}, '%')")
    List<Product> queryByName(@Param("name") String name);

    @Insert("INSERT INTO product(name, price, stock, user_id) VALUES(#{name}, #{price}, #{stock}, #{userId})")
    @Options(useGeneratedKeys = true, keyProperty = "id")   // 插入后把自增 id 回填进对象
    void insert(Product product);

    @Update("UPDATE product SET name=#{name}, price=#{price}, stock=#{stock}, user_id=#{userId} WHERE id=#{id}")
    void update(Product product);

    @Delete("DELETE FROM product WHERE id=#{id}")
    void deleteById(@Param("id") Long id);

    @Select("SELECT * FROM product WHERE id=#{id}")
    Product selectById(@Param("id") Long id);
}