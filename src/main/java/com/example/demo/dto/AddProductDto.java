package com.example.demo.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AddProductDto {

    @NotBlank(message = "Product name cannot be empty or blank")
    private String name;

    @NotBlank(message = "Please provide a valid product description")
    private String description;

    @NotNull(message = "Price is required")
    @Positive(message = "Price must be a positive number greater than 0")
    private Double price;

    @NotNull(message = "Stock count is required")
    @Min(value = 0, message = "Stock count cannot be negative")
    @JsonProperty("stock_count")
    private Integer stockCount;

    @NotNull(message = "Product visibility status (active) must be specified")
    private Boolean active;
}
