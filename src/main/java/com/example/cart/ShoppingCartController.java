package com.example.cart;

import com.example.kafka.events.CartSavedEvent;
import com.example.kafka.producer.KafkaProducerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/cart")
public class ShoppingCartController {

    @Autowired
    private ShoppingCartService service;

    @Autowired
    private KafkaProducerService kafkaProducerService;

    @Autowired

    @GetMapping("/check-srevice")
    public String checkService() {
        return "up";
    }

    @PostMapping
    public ShoppingCart save(@RequestBody ShoppingCart cart) {
        cart.setLast_update_timestamp(Instant.now());
        ShoppingCart savedCart = service.save(cart);

        CartSavedEvent event=new CartSavedEvent();
        event.setUserid(savedCart.getUserid());
        event.setItem_count(savedCart.getItem_count());
        event.setLast_update_timestamp(Instant.now());

        kafkaProducerService.sendCartAddedEventMessage(event);
        return savedCart  ;
    }

    @GetMapping("/{userid}")
    public Optional<ShoppingCart> get(@PathVariable String userid) {
        return service.findById(userid);
    }

    @GetMapping
    public List<ShoppingCart> getAll() {
        return service.findAll();
    }

    @DeleteMapping("/{userid}")
    public String delete(@PathVariable String userid) {
        service.deleteById(userid);
        kafkaProducerService.sendMessage("Cart deleted: User Id: " + userid  );
        return "Cart deleted";
    }
}
