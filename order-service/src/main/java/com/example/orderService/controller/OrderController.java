package com.example.orderService.controller;

import com.example.orderService.dto.ProductDTO;
import com.example.orderService.entity.Order;
import com.example.orderService.exception.ProductNotFoundException;
import com.example.orderService.feign.ProductClient;
import com.example.orderService.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
@RefreshScope
public class OrderController {

    private final OrderRepository orderRepository;
    private final ProductClient productClient;

    @Value("${mes-config-ms.commandes-last}")
    private int days;

    @PostMapping
    public Order saveOrder(@RequestBody Order order) {
        try {
            order.setProduct(productClient.getProductById(order.getProductId()));
            order.setOrderDate(LocalDate.now());
            return orderRepository.save(order);
        } catch (Exception e) {
            throw new ProductNotFoundException("Le produit " + order.getProductId() + " n'existe pas.");
        }
    }

    @GetMapping("/{id}")
    public Order getOrder(@PathVariable Long id) {
        Order order = orderRepository.findById(id).get();
        order.setProduct(productClient.getProductById(order.getProductId()));
        return order;
    }

    @GetMapping("/config-test")
    public String getConfig() {
        return "Affichage des commandes des " + days + " derniers jours.";
    }
}
