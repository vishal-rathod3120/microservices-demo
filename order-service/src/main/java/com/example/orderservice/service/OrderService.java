package com.example.orderservice.service;

import com.example.orderservice.client.UserClient;
import com.example.orderservice.kafka.OrderProducer;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private final UserClient userClient;
    private final OrderProducer orderProducer;

    public OrderService(UserClient userClient, OrderProducer orderProducer) {
        this.userClient = userClient;
        this.orderProducer = orderProducer;
    }

    public String createOrder(Long userId) {
        String user = userClient.getUser(userId);
        orderProducer.sendOrderCreatedEvent("Order created for userId: " + userId);
        return "Order created for " + user;
    }
}
