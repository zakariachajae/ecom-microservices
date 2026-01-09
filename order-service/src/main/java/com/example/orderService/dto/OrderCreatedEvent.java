package com.example.orderService.dto;

public record OrderCreatedEvent(
        Long orderId,
        Long productId,
        Integer quantity
) {
}
