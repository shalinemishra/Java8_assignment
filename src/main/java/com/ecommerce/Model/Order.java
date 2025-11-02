package com.ecommerce.Model;

import java.time.LocalDate;
import java.util.List;
import lombok.Data;

@Data
public class Order {
    private Long id;
    private LocalDate orderDate;
    private double totalAmount;
    private String status;
    private List<OrderItem> items;
}