package com.example.SpringBootDemo.service;

import com.example.SpringBootDemo.dto.ProductDTO;
import com.example.SpringBootDemo.entity.Product;
import com.example.SpringBootDemo.mapper.ProductMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    @Autowired
    private ProductMapper productMapper;

    public List<ProductDTO> getProductList() {
        return productMapper.getProductList().stream().map(this::getProductDTO).toList();
    }

    public List<ProductDTO> getProductByName(String name) {
        return productMapper.queryByName(name).stream().map(this::getProductDTO).toList();
    }

    private ProductDTO getProductDTO(Product product) {
        ProductDTO productDTO = new ProductDTO();
        productDTO.setId(product.getId());
        productDTO.setName(product.getName());
        productDTO.setPrice(product.getPrice());
        return productDTO;
    }
}
