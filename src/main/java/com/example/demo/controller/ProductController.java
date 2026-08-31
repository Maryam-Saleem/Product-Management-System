package com.example.demo.controller;

import com.example.demo.dto.AddProductDto;
import com.example.demo.dto.ProductDto;
import com.example.demo.dto.UpdateProductDto;
import com.example.demo.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/product")
@RestController
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/all-products")
    public List<ProductDto> getProductById() {
        return productService.findAllProducts();
    }

    @GetMapping("/{id}")
    public ProductDto getProductById(@PathVariable Long id) {
        return productService.findById(id);

    }

    @PostMapping("/add")
    public ProductDto addProduct(@Valid  @RequestBody AddProductDto productDto) {
        return productService.addProduct(productDto);
    }

    @PutMapping("/update/{id}")
    public ProductDto updateProduct(@PathVariable Long id, @Valid @RequestBody UpdateProductDto updateProductDto) {
        return productService.updateProduct(id, updateProductDto);
    }

    @DeleteMapping("/delete-by-id/{id}")
    public void deleteProductById(@PathVariable long id) {
        productService.deleteProductById(id);
    }
}
