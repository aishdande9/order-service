package com.example.order_service.controller;

import com.example.order_service.service.ProductServiceClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
public class OrderController {

    private final ProductServiceClient productServiceClient;

    public OrderController(ProductServiceClient productServiceClient) {
        this.productServiceClient = productServiceClient;
    }

    @GetMapping("/orders/{productId}")
    public Mono<String> createOrder(@PathVariable String productId) {
        return productServiceClient.getProductById(productId)
                .map(product -> "Order created for product: " + product.getName() + " with price: $" + product.getPrice());
    }
}
