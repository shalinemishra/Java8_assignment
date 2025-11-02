package com.ecommerce.Model;

import lombok.Data;

import java.time.LocalDate;

@Data
public class Customer {
    private Long id;
    private String name;
    private String email;
    private LocalDate registrationDate;
}