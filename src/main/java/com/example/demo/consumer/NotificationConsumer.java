package com.example.demo.consumer;

import org.springframework.kafka.annotation.KafkaListener;

public class NotificationConsumer {
    @KafkaListener(topics = "orders", groupId = "notification-group")
    public void consume(String message)
    {
        System.out.println("recieived new order notification: "+message);
    }
}
