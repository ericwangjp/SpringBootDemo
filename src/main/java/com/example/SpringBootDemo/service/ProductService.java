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
        productDTO.setStock(product.getStock());
        productDTO.setUserId(product.getUserId());
        return productDTO;
    }

    public ProductDTO addProduct(ProductDTO productDTO){
        Product product = new Product();
        product.setName(productDTO.getName());
        product.setPrice(productDTO.getPrice());
        product.setStock(productDTO.getStock());
        product.setUserId(productDTO.getUserId());
        productMapper.insert(product);
        productDTO.setId(product.getId());
        return productDTO;
    }

    public ProductDTO updateProduct(ProductDTO productDTO){
        Product product = new Product();
        product.setId(productDTO.getId());
        product.setName(productDTO.getName());
        product.setPrice(productDTO.getPrice());
        product.setStock(productDTO.getStock());
        product.setUserId(productDTO.getUserId());
        productMapper.update(product);
        return productDTO;
    }

    public long deleteProductById(long id){
        productMapper.deleteById(id);
        return id;
    }

    public ProductDTO getProductById(long id) {
        Product product = productMapper.selectById(id);
        if (product == null) {
            return null;
        }
        return getProductDTO(product);
    }
}