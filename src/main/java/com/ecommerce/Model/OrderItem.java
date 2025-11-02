package com.ecommerce.Model;

import lombok.Data;

@Data
public class OrderItem {
    private Long id;
    private Product product;
    private int quantity;
    private double productPrice;
}