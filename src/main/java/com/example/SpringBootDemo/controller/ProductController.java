package com.example.SpringBootDemo.controller;

import com.example.SpringBootDemo.common.ErrorCode;
import com.example.SpringBootDemo.common.Result;
import com.example.SpringBootDemo.dto.ProductDTO;
import com.example.SpringBootDemo.entity.Product;
import com.example.SpringBootDemo.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    @Autowired
    private ProductService productService;

    @GetMapping("/list")
    public Result<List<ProductDTO>> getProductList() {
        return Result.success(productService.getProductList());
    }

    @GetMapping("/queryByName")
    public Result<List<ProductDTO>> getProductByName(@RequestParam String name) {
        return Result.success(productService.getProductByName(name));
    }

    @PostMapping("/add")
    public Result<ProductDTO> addProduct(@RequestBody ProductDTO productDTO){
        return Result.success(productService.addProduct(productDTO));
    }

    @PutMapping("/update")
    public Result<ProductDTO> updateProduct(@RequestBody ProductDTO productDTO){
        return Result.success(productService.updateProduct(productDTO));
    }

    @DeleteMapping("/{id}")
    public Result<Long> deleteProductById(@PathVariable long id){
        return Result.success(productService.deleteProductById(id));
    }

    @GetMapping("/{id}")
    public Result<ProductDTO> getProductById(@PathVariable long id){
        ProductDTO productDTO = productService.getProductById(id);
        if (productDTO == null) {
            return Result.error(ErrorCode.NOT_FOUND.getCode(), "产品不存在");
        }
        return Result.success(productDTO);
    }
}
