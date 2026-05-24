package com.project.product.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter @Setter @ToString @AllArgsConstructor @NoArgsConstructor
public class Product{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String urlImage;
    @Column(columnDefinition = "TEXT")
    private String description;
    private String title;
    private double price;
    private double priceInRon;
    private double exchangeRate;
}
