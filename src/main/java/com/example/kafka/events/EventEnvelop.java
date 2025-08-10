package com.example.kafka.events;

import lombok.Data;

import java.time.Instant;

@Data
public class EventEnvelop<T> {

    private String eventType;
    private T payload;
    private Instant timestamp;
}
