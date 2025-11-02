// java
package com.ecommerce.service;

import com.ecommerce.Model.Order;
import com.ecommerce.Model.OrderItem;
import com.ecommerce.Model.Product;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Supplier;
import java.util.stream.Collectors;

@Service
public class OrderService {

    private final List<Order> orders = new ArrayList<>();
    private final List<Product> products = new ArrayList<>();

    public Product addProduct(Product product) {
        product.setId(orderIdSupplier.get());
        products.add(product);
        return product;
    }

    public Order addOrder(List<OrderItem> orderItems) {
        Order order = new Order();
        order.setId(orderIdSupplier.get());
        order.setOrderDate(LocalDate.now());
        order.setStatus("CREATED");
        order.setItems(orderItems);

        double total = orderItems.stream()
                .mapToDouble(i -> i.getProduct().getPrice() * i.getQuantity())
                .sum();
        order.setTotalAmount(total);

        orderItems.forEach(item ->
                products.stream()
                        .filter(p -> p.getId().equals(item.getProduct().getId()))
                        .findFirst()
                        .ifPresent(p -> p.setStockQuantity(p.getStockQuantity() - item.getQuantity()))
        );

        orders.add(order);
        return order;
    }

    public List<Order> getHighValueOrders(double threshold) {
        return orders.stream()
                .filter(o -> o.getTotalAmount() > threshold)
                .collect(Collectors.toList());
    }
//Display orders in sorted order (Lambda + Comparator).
    public List<Order> getSortedOrders() {
        return orders.stream()
                .sorted(Comparator.comparingDouble(Order::getTotalAmount).reversed())
                .collect(Collectors.toList());
    }

    public Map<String, Double> getCategoryWiseSalesSummary() {
        return orders.stream()
                .flatMap(o -> o.getItems().stream())
                .collect(Collectors.groupingBy(
                        item -> item.getProduct().getCategory(),
                        Collectors.summingDouble(item -> item.getProductPrice() * item.getQuantity())
                ));
    }
  //Use Supplier for generating unique order IDs
    Supplier<Long> orderIdSupplier = new Supplier<Long>() {
        private AtomicLong counter = new AtomicLong(1000);
        @Override
        public Long get() {
            return counter.getAndIncrement();
        }
    };


    public List<Order> getAllOrders() {
        return Collections.unmodifiableList(orders);
    }

    public List<Product> getAllProducts() {
        return Collections.unmodifiableList(products);
    }

    public boolean updateStock(Long id, int quantity) {
        Optional<Product> productOpt = products.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst();
        if (productOpt.isPresent()) {
            Product product = productOpt.get();
            product.setStockQuantity(product.getStockQuantity() + quantity);
           // product.save(product);
            return true;
        } else {
            return false;
        }
    }
}
