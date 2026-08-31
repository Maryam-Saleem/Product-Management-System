package com.example.demo.mapper;

import com.example.demo.dao.entity.BaseEntity;
import com.example.demo.dao.entity.ProductEntity;
import com.example.demo.dto.AddProductDto;
import com.example.demo.dto.ProductDto;

import java.util.List;
import java.util.stream.Collectors;

public class ProductMapper {
    public static ProductDto mapToDto(ProductEntity entity) {
        ProductDto productDto = new ProductDto();
        productDto.setId(entity.getId());
        productDto.setName(entity.getName());
        productDto.setDescription(entity.getDescription());
        productDto.setPrice(entity.getPrice());
        productDto.setActive(entity.isActive());
        productDto.setStockCount(entity.getStockCount());
        productDto.setCreatedAt(entity.getCreatedAt());
        productDto.setUpdatedAt(entity.getUpdatedAt());
        return productDto;
    }

    public static ProductEntity mapToDao(AddProductDto productDto) {
        ProductEntity entity = new ProductEntity();
        entity.setName(productDto.getName());
        entity.setDescription(productDto.getDescription());
        entity.setPrice(productDto.getPrice());
        entity.setActive(productDto.getActive());
        entity.setStockCount(productDto.getStockCount());
        return entity;
    }

    public static List<ProductDto> mapToListOfDto(List<ProductEntity> productEntities) {
        return productEntities.stream()
                .map(ProductMapper::mapToDto)
                .collect(Collectors.toList());
    }
}
