package com.project.product.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class ProductDto {
    @NotEmpty(message = "Url image cannot be empty!")
    private String urlImage;

    @NotEmpty(message = "Product description cannot be empty!")
    private String description;

    @NotEmpty(message = "Product title cannot be empty!")
    private String title;

    @NotNull(message = "The price cannot be null!")
    @Positive(message = "The price has to be a positive number!")
    private double price;

}
