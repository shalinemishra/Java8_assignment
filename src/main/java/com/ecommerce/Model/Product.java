package com.ecommerce.Model;

import lombok.Data;

@Data
public class Product {
    private Long id;
    private String name;
    private String category;
    private double price;
    private int stockQuantity;
}