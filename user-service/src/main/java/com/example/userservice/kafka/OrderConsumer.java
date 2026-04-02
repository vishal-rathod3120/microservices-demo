package com.example.userservice.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class OrderConsumer {

    @KafkaListener(topics = "order-created", groupId = "user-service-group")
    public void consume(String message) {
        System.out.println("Kafka message received: " + message);
    }
}
