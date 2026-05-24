package com.project.product.mapper;

import com.project.product.dto.FullProductDto;
import com.project.product.dto.ProductDto;
import com.project.product.entity.Product;

public class ProductMapper {

    public static ProductDto mapToProductDto(Product product) {

        ProductDto dto = new ProductDto();

        dto.setDescription(product.getDescription());
        dto.setPrice(product.getPrice());
        dto.setTitle(product.getTitle());
        dto.setUrlImage(product.getUrlImage());

        return dto;
    }

    public static Product mapToProduct(ProductDto dto) {

        Product product = new Product();

        product.setDescription(dto.getDescription());
        product.setPrice(dto.getPrice());
        product.setTitle(dto.getTitle());
        product.setUrlImage(dto.getUrlImage());

        return product;
    }

    public static FullProductDto mapToFullProductDto(Product product) {

        FullProductDto dto = new FullProductDto();

        dto.setDescription(product.getDescription());
        dto.setPrice(product.getPrice());
        dto.setTitle(product.getTitle());
        dto.setUrlImage(product.getUrlImage());
        dto.setExchangeRate(product.getExchangeRate());
        dto.setPriceInRon(product.getPriceInRon());
        dto.setId(product.getId());

        return dto;
    }

    public static Product mapToProduct(FullProductDto dto) {

        Product product = new Product();

        product.setDescription(dto.getDescription());
        product.setPrice(dto.getPrice());
        product.setTitle(dto.getTitle());
        product.setUrlImage(dto.getUrlImage());
        product.setPriceInRon(dto.getPriceInRon());
        product.setExchangeRate(dto.getExchangeRate());

        return product;
    }
}
