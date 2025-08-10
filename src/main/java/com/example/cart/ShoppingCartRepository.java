package com.example.cart;

import org.springframework.data.cassandra.repository.CassandraRepository;

public interface ShoppingCartRepository extends CassandraRepository<ShoppingCart, String> {
}