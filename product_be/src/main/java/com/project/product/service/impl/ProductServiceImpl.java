package com.project.product.service.impl;

import com.project.product.constants.ProductConstants;
import com.project.product.dto.FullProductDto;
import com.project.product.dto.ProductDto;
import com.project.product.entity.Product;
import com.project.product.exception.ResourceNotFoundException;
import com.project.product.mapper.ProductMapper;
import com.project.product.repository.ProductRepository;
import com.project.product.service.IProductService;
import com.project.product.service.IScrapingService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class ProductServiceImpl implements IProductService {
    private Double exchangeRate;
    private LocalDate lastRateDate;
    private final IScrapingService ScrapingService;
    private final ProductRepository productRepository;

    public ProductServiceImpl(IScrapingService iScrapingService, ProductRepository productRepository){
        this.ScrapingService = iScrapingService;
        this.productRepository = productRepository;
    }

    @Override
    public void checkProducts() {
        // update exchangeRate if needed
        updateExchangeRate();

        // scrape the products
        List<ProductDto> products = ScrapingService.scrapeProducts();
        for(ProductDto scrapedProduct: products){
            Optional<Product> product = productRepository.findByTitle(scrapedProduct.getTitle());
            if(product.isPresent()){
                ProductDto productDto = ProductMapper.mapToProductDto(product.get());
                if(!productDto.equals(scrapedProduct)){
                    updateProductsExchangeRateAndPriceInRon(scrapedProduct, Optional.of(product.get().getId()));
                }
            }
            else{
                updateProductsExchangeRateAndPriceInRon(scrapedProduct, Optional.empty());
            }
        }
    }

    public List<FullProductDto> fetchAllProducts() {
        List<Product> products = productRepository.findAll();

        if (products.isEmpty()) {
            throw new ResourceNotFoundException(ProductConstants.NO_PRODUCT_FOUND_MESSAGE);
        }

        return products.stream()
                .map(ProductMapper::mapToFullProductDto)
                .toList();
    }

    @Override
    public boolean updateProduct(ProductDto productDto) {
        Product product = productRepository.findByTitle(productDto.getTitle()).orElseThrow(
                () -> new ResourceNotFoundException(ProductConstants.PRODUCT_NOT_FOUND_MESSAGE)
        );
        product.setDescription(productDto.getDescription());
        product.setUrlImage(productDto.getUrlImage());
        product.setPrice(productDto.getPrice());
        product.setPriceInRon(productDto.getPrice() * product.getExchangeRate());

        productRepository.save(product);

        return true;

    }

    @Override
    public boolean deleteProduct(long id) {
        Product product = productRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException(ProductConstants.PRODUCT_NOT_FOUND_MESSAGE)
        );

        productRepository.deleteById(product.getId());
        return true;
    }

    private void updateProductsExchangeRateAndPriceInRon(ProductDto productDto, Optional<Long> productId){
        Product updatedProduct = ProductMapper.mapToProduct(productDto);
        productId.ifPresent(updatedProduct::setId);
        updatedProduct.setExchangeRate(exchangeRate);
        double priceInRon = productDto.getPrice() * exchangeRate;
        updatedProduct.setPriceInRon(priceInRon);
        productRepository.save(updatedProduct);
    }

    private void updateExchangeRate() {

        LocalDate today = LocalDate.now();

        if (exchangeRate == null || lastRateDate == null || !lastRateDate.equals(today)) {

            exchangeRate = ScrapingService.getUsdRate();
            lastRateDate = today;
        }
    }


}
