package com.example.SpringBootDemo.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;

public class ProductDTO {
    @Schema(description = "商品id", example = "1")
    private Long id;
    @Schema(description = "商品名称", example = "机械键盘")
    private String name;
    @Schema(description = "商品价格（元）", example = "199.00")
    private BigDecimal price;
    @Schema(description = "库存")
    private Integer stock;
    @Schema(description = "关联用户id")
    private Long userId;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }
}