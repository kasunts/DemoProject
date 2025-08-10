package com.example.kafka.events;

import lombok.Data;

import java.time.Instant;

@Data
public class CartSavedEvent {
    private String userid;
    private int item_count;
    private Instant last_update_timestamp;
}
