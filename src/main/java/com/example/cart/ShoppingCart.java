package com.example.cart;

import lombok.Data;
import org.springframework.data.cassandra.core.mapping.PrimaryKey;
import org.springframework.data.cassandra.core.mapping.Table;

import java.time.Instant;

@Data
@Table("shopping_cart")
public class ShoppingCart {

    @PrimaryKey
    private String userid;
    private int item_count;
    private Instant last_update_timestamp;

    // Getters and setters

    public String getUserid() {
        return userid;
    }

    public void setUserid(String userid) {
        this.userid = userid;
    }

    public int getItem_count() {
        return item_count;
    }

    public void setItem_count(int item_count) {
        this.item_count = item_count;
    }

    public Instant getLast_update_timestamp() {
        return last_update_timestamp;
    }

    public void setLast_update_timestamp(Instant last_update_timestamp) {
        this.last_update_timestamp = last_update_timestamp;
    }
}
