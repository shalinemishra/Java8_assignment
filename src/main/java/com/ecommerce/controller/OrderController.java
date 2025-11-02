package com.ecommerce.controller;



import com.ecommerce.Model.Order;
import com.ecommerce.Model.OrderItem;
import com.ecommerce.Model.Product;
import com.ecommerce.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Supplier;

@RestController
@RequestMapping("/api")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping("/products")
    public Product addProduct(@RequestBody Product product) {
        return orderService.addProduct(product);
    }

   //Add new orders, auto-calculate total using Streams
    @PostMapping("/orders")
    public Order createOrder(@RequestBody List<OrderItem> items) {
        return orderService.addOrder(items);
    }

    //Filter high-value orders
    @GetMapping("/orders/high-value")
    public List<Order> getHighValueOrders(@RequestParam(name = "threshold") double threshold) {
        return orderService.getHighValueOrders(threshold);
    }

    //Generate category-wise sales summary
    @GetMapping("/sales/summary")
    public Map<String, Double> getCategoryWiseSalesSummary() {
        return orderService.getCategoryWiseSalesSummary();
    }

   //  Display orders in sorted order (Lambda + Comparator).
    @GetMapping("/orders/sorted")
    public List<Order> getSortedOrders() {
        return orderService.getSortedOrders();
    }

   //Handle stock updates safely using Optional
    @PutMapping("/products/{id}/stock")
    public ResponseEntity<String> updateStock(@PathVariable Long id, @RequestParam int quantity) {
        if (orderService.updateStock(id,quantity)) {
                   return ResponseEntity.ok("Stock updated");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Product not found");
        }
    }
}