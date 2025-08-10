package com.example.kafka.consumer;

import com.example.kafka.events.CartSavedEvent;
import com.example.kafka.events.EventEnvelop;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumerService {

    private final ObjectMapper mapper = new ObjectMapper();
    {
        mapper.registerModule(new JavaTimeModule());
    }

    @KafkaListener(topics = "test-topic", groupId = "group_id",
            containerFactory = "kafkaListenerContainerFactory")
    public void consume(String message) {
        System.out.println("Message received: " + message);
    }

    @KafkaListener(topics = "event-topic", groupId = "group_id" ,
            containerFactory = "kafkaGenericListenerContainerFactory" )
    public void consumeEvent(EventEnvelop event) {
        String type = event.getEventType();
        Object payload = event.getPayload();

        switch (type) {
            case "CartAddedEvent":
                CartSavedEvent cart = mapper.convertValue(payload, CartSavedEvent.class);
                System.out.println("🛒 Cart Added Event: " + cart );
                break;

            case "ProductAddedEvent":
               /* ProductAddedEvent product = mapper.convertValue(payload, ProductAddedEvent.class);
                System.out.println("Product Event: " + product.getProductId());*/
                break;

            default:
                System.out.println("Unknown event type: " + type);
        }
    }

    @KafkaListener(topics = "email-topic", groupId = "group_id")
    public void consumeEmail(String message) {
        System.out.println("Email Message received: " + message);
    }
}
