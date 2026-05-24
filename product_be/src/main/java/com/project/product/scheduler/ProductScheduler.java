package com.project.product.scheduler;

import com.project.product.service.IProductService;
import lombok.AllArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@AllArgsConstructor
@Component
public class ProductScheduler {
    private final IProductService productService;

    @Scheduled(cron = "0 0 12-18 * * *")
//    @Scheduled(cron = "*/10 * * * * *")
    public void run() {
        System.out.println("SCHEDULER RUNNING");
        productService.checkProducts();
    }
}
