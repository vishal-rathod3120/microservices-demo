package com.example.orderservice.controller;

import com.example.orderservice.client.UserClient;
import com.example.orderservice.kafka.OrderProducer;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final UserClient userClient;
    private final OrderProducer orderProducer;

    public OrderController(UserClient userClient, OrderProducer orderProducer) {
        this.userClient = userClient;
        this.orderProducer = orderProducer;
    }

    @GetMapping("/{id}")
    public String getOrder(@PathVariable Long id) {
        return "Order found with id: " + id;
    }

    @PostMapping
    public String createOrder(@RequestParam Long userId) {
        String userResponse = userClient.getUser(userId);

        String eventMessage = "Order created for userId: " + userId;
        orderProducer.sendOrderCreatedEvent(eventMessage);

        return "Order created. User service says: " + userResponse;
    }
}