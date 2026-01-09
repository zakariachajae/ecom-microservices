package com.example.orderService.event;

import com.example.orderService.dto.OrderCreatedEvent;
import com.example.orderService.entity.Order;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

import static com.example.orderService.config.RabbitMQConfig.ORDER_EXCHANGE;

@Component
@RequiredArgsConstructor
public class RabbitMQOrderEventPublisher {

    private final RabbitTemplate rabbitTemplate;

    public void publishOrderCreatedEvent(Order order) {
        OrderCreatedEvent event = new OrderCreatedEvent(
                order.getId(),
                order.getProductId(),
                order.getQuantity()
        );
        rabbitTemplate.convertAndSend(ORDER_EXCHANGE, "order.created", event);
    }
}

