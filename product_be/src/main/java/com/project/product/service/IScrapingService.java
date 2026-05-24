package com.project.product.service;

import com.project.product.dto.ProductDto;

import java.util.List;

public interface IScrapingService {
    double getUsdRate();
    List<ProductDto> scrapeProducts();

}
