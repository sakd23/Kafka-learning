package com.example.demo.producer;


import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class OrderProducer {
    private final KafkaTemplate<String,String> kafkaTemplate;
    private static final String TOPIC="orders";
    public OrderProducer(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendOrder(String order)
    {
        kafkaTemplate.send(TOPIC,order);
        System.out.println("Order sent: "+order);

    }
}
