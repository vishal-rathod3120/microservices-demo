package com.example.userservice.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class OrderEventListener {

    @KafkaListener(topics = "order-created", groupId = "user-service-group")
    public void handleOrderEvent(String message) {
        System.out.println("Received order event: " + message);
    }
}
