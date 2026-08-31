package com.example.demo.service.impl;

import com.example.demo.dao.entity.ProductEntity;
import com.example.demo.dto.AddProductDto;
import com.example.demo.dto.ProductDto;
import com.example.demo.dto.UpdateProductDto;
import com.example.demo.exception.RecordNotFoundException;
import com.example.demo.mapper.ProductMapper;
import com.example.demo.repository.ProductRepository;
import com.example.demo.service.ProductService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public ProductDto findById(Long id) {
        ProductEntity productEntity = productRepository.findById(id)
                .orElseThrow(() -> new RecordNotFoundException("Product not found with id: " + id));

        return ProductMapper.mapToDto(productEntity);
    }

    @Override
    public ProductDto addProduct(AddProductDto productDto) {
        ProductEntity productEntity = ProductMapper.mapToDao(productDto);
        productRepository.save(productEntity);
        return ProductMapper.mapToDto(productEntity);
    }

    @Override
    public ProductDto updateProduct(Long id, UpdateProductDto updateProductDto) {
        ProductEntity productEntity = productRepository.findById(id)
                .orElseThrow(() -> new RecordNotFoundException("Product not found with id: " + id));

        if(updateProductDto.getName() != null) {
            productEntity.setName(updateProductDto.getName());
        }

        if (updateProductDto.getDescription() != null) {
            productEntity.setDescription(updateProductDto.getDescription());
        }

        if (updateProductDto.getPrice() != null) {
            productEntity.setPrice(updateProductDto.getPrice());
        }

        if (updateProductDto.getStockCount() != null) {
            productEntity.setStockCount(updateProductDto.getStockCount());
        }

        if (updateProductDto.getActive() != null) {
            productEntity.setActive(updateProductDto.getActive());
        }

        ProductEntity updatedProduct = productRepository.save(productEntity);
        return ProductMapper.mapToDto(updatedProduct);
    }

    @Override
    public void deleteProductById(long id) {
        productRepository.deleteById(id);
    }

    @Override
    public List<ProductDto> findAllProducts() {
        List<ProductEntity> productEntities = productRepository.findAll();

        return ProductMapper.mapToListOfDto(productEntities);
    }
}
