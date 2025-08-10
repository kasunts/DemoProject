package com.example.cart;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Slf4j
@Service
public class ShoppingCartService {

    @Autowired
    private ShoppingCartRepository repository;

    public ShoppingCart save(ShoppingCart cart) {


        return repository.save(cart);
    }

    public Optional<ShoppingCart> findById(String userid) {
        return repository.findById(userid);
    }

    public List<ShoppingCart> findAll() {
        return repository.findAll();
    }

    public void deleteById(String userid) {
       if (repository.findById(userid).isPresent() ){
           repository.findById(userid).ifPresent(System.out::println);
           repository.deleteById(userid);
       }else {
           throw new RuntimeException("Cart not found");
       }



    }


}
