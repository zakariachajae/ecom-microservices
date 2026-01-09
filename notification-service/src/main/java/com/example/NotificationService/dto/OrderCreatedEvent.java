package com.example.NotificationService.dto;

public record OrderCreatedEvent(
        Long orderId,
        Long productId,
        Integer quantity
) {
}
