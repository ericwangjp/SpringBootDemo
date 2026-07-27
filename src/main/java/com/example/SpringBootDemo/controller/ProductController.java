package com.example.SpringBootDemo.controller;

import com.example.SpringBootDemo.dto.ProductDTO;
import com.example.SpringBootDemo.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    @Autowired
    private ProductService productService;

    @GetMapping("/list")
    public List<ProductDTO> getProductList() {
        return productService.getProductList();
    }

    @GetMapping("/queryByName")
    public List<ProductDTO> getProductByName(@RequestParam String name) {
        return productService.getProductByName(name);
    }
}
