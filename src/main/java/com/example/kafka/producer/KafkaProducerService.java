package com.example.kafka.producer;

import com.example.kafka.events.CartSavedEvent;
import com.example.kafka.events.EventEnvelop;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
@RequiredArgsConstructor
public class KafkaProducerService {

    private static final String TOPIC = "test-topic";
    private static final String EVENT_TOPIC = "event-topic";


    private final KafkaTemplate<String, String> kafkaTemplate;
    private final KafkaTemplate<String, Object> kafkaGenericTemplate;

    public void sendMessage(String message) {
        kafkaTemplate.send(TOPIC, message);
        System.out.println("Message sent: " + message);
    }

    public void sendCartAddedEventMessage(CartSavedEvent event) {

        EventEnvelop<CartSavedEvent> envelope = new EventEnvelop<>();
        envelope.setEventType("CartAddedEvent");
        envelope.setPayload(event);
        envelope.setTimestamp(Instant.now());

        kafkaGenericTemplate.send(EVENT_TOPIC, envelope);
        System.out.println("kafkaGenericTemplate Message sent: " + envelope);
    }
}
