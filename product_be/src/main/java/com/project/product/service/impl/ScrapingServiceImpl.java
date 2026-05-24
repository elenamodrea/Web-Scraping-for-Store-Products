package com.project.product.service.impl;

import com.project.product.constants.ScrapingConstants;
import com.project.product.dto.ProductDto;
import com.project.product.service.IScrapingService;
import jakarta.annotation.PostConstruct;
import lombok.AllArgsConstructor;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class ScrapingServiceImpl implements IScrapingService {
    private final WebDriver webDriver;

    @PostConstruct
    public void init() {
        webDriver.manage().window().maximize();
    }

    @Override
    public List<ProductDto> scrapeProducts() {
        List<ProductDto> products = new ArrayList<>();
        int page = 1;
        webDriver.get("https://www.web-scraping.dev/login");

        // check if you are already logged in
        if(!isLoggedIn()){
            // login
            webDriver.findElement(By.name(ScrapingConstants.USERNAME_TEXT)).sendKeys(ScrapingConstants.USERNAME);
            webDriver.findElement(By.name(ScrapingConstants.PASSWORD_TEXT)).sendKeys(ScrapingConstants.PASSWORD);
            webDriver.findElement(By.cssSelector("button[type='submit']")).click();
        }

        while(true){
            // go to products pages
            webDriver.get("https://www.web-scraping.dev/products?category=consumables&page=" + page);

            List<WebElement> productsContainers = webDriver.findElements(By.cssSelector(".row.product"));
            System.out.println(productsContainers);

            if(productsContainers.isEmpty()){
                // that means that we don't have anymore pages to look for products
                break;
            }

            for (WebElement product : productsContainers) {
                // retrieve imageUrl
                String imageUrl = product.findElement(By.cssSelector("img"))
                        .getAttribute("src");

                // retrieve title
                String title =
                        product.findElement(By.cssSelector("h3 a")).getText();

                // retrieve description
                String description =
                        product.findElement(By.cssSelector(".short-description"))
                                .getText();

                // retrieve price
                String priceText =
                        product.findElement(By.cssSelector(".price"))
                                .getText();

                double price = Double.parseDouble(priceText);

                // create a dto with the product information
                ProductDto productDto = new ProductDto();

                productDto.setTitle(title);
                productDto.setDescription(description);
                productDto.setPrice(price);
                productDto.setUrlImage(imageUrl);
                if(!products.contains(productDto)){
                    products.add(productDto);
                }

            }
            page++;
        }

        return products;

    }

    @Override
    public double getUsdRate() {
        webDriver.get("https://www.bnr.ro/899-dolarul-american");

        WebDriverWait wait = new WebDriverWait(webDriver, Duration.ofSeconds(40));

        WebElement rateElement = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".g-dayvalues h4")
                )
        );

        String rateText = rateElement.getText();

        return Double.parseDouble(rateText.replace(",", "."));
}

    private boolean isLoggedIn() {

        return webDriver.findElements(By.name("username")).isEmpty();
    }
}
