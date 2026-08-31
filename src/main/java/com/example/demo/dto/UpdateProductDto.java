package com.example.demo.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateProductDto {
    private String name;
    private String description;

    @Positive(message = "Price must be a positive number greater than 0")
    private Double price;

    @Min(value = 0, message = "Stock count cannot be negative")
    @JsonProperty("stock_count")
    private Integer stockCount;
    private Boolean active;
}
