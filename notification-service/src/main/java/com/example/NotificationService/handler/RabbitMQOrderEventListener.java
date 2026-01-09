package com.example.NotificationService.handler;

import com.example.NotificationService.dto.OrderCreatedEvent;
import com.example.NotificationService.service.EmailService;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.annotation.RabbitHandler;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
@RabbitListener(queues = "order-notification.queue")
@RequiredArgsConstructor
public class RabbitMQOrderEventListener {

    private final EmailService emailService;
    @RabbitHandler
    public void handleOrderCreated(OrderCreatedEvent event) {
        emailService.sendOrderConfirmation(event.productId(), event.orderId());
    }
}

