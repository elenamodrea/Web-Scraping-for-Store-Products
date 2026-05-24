package com.project.product.service;

import com.project.product.dto.FullProductDto;
import com.project.product.dto.ProductDto;

import java.util.List;

public interface IProductService {
    void checkProducts();
    List<FullProductDto> fetchAllProducts();
    boolean updateProduct(ProductDto productDto);
    boolean deleteProduct(long id);
}
