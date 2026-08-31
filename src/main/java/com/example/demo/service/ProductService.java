package com.example.demo.service;

import com.example.demo.dto.AddProductDto;
import com.example.demo.dto.ProductDto;
import com.example.demo.dto.UpdateProductDto;

import java.util.List;

public interface ProductService {
    ProductDto findById(Long id);
    ProductDto addProduct(AddProductDto productDto);
    ProductDto updateProduct(Long id, UpdateProductDto updateProductDto);
    void deleteProductById(long id);
    List<ProductDto> findAllProducts();
}
