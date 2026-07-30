package com.example.SpringBootDemo.controller;

import com.example.SpringBootDemo.common.ErrorCode;
import com.example.SpringBootDemo.common.Result;
import com.example.SpringBootDemo.dto.ProductDTO;
import com.example.SpringBootDemo.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@Tag(name = "商品管理", description = "商品的增删改查接口")
public class ProductController {
    @Autowired
    private ProductService productService;

    @Operation(summary = "查询商品列表", description = "返回 practice_db 中所有商品列表")
    @GetMapping("/list")
    public Result<List<ProductDTO>> getProductList() {
        return Result.success(productService.getProductList());
    }

    @Operation(summary = "根据商品名称查询商品信息")
    @Parameter(description = "商品名称", example = "鼠标")
    @GetMapping("/queryByName")
    public Result<List<ProductDTO>> getProductByName(@RequestParam String name) {
        return Result.success(productService.getProductByName(name));
    }

    @PostMapping("/add")
    public Result<ProductDTO> addProduct(@RequestBody ProductDTO productDTO) {
        return Result.success(productService.addProduct(productDTO));
    }

    @PutMapping("/update")
    public Result<ProductDTO> updateProduct(@RequestBody ProductDTO productDTO) {
        return Result.success(productService.updateProduct(productDTO));
    }

    @DeleteMapping("/{id}")
    public Result<Long> deleteProductById(@PathVariable long id) {
        return Result.success(productService.deleteProductById(id));
    }

    @GetMapping("/{id}")
    public Result<ProductDTO> getProductById(@PathVariable long id) {
        ProductDTO productDTO = productService.getProductById(id);
        if (productDTO == null) {
            return Result.error(ErrorCode.NOT_FOUND.getCode(), "产品不存在");
        }
        return Result.success(productDTO);
    }
}
