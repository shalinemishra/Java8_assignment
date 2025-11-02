package com.ecommerce.Model;

import lombok.Data;

import java.time.LocalDate;

@Data
public class Payment {
    private Long id;
    private String paymentMode;
    private LocalDate paymentDate;
    private double amount;
}