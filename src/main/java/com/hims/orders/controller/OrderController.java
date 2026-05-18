package com.hims.orders.controller;

import com.hims.orders.avro.Order;
import com.hims.orders.dto.OrderRequest;
import com.hims.orders.event.OrderEvent;
import com.hims.orders.producer.OrderProducer;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
public class OrderController {
    private final OrderProducer producer;

    public OrderController(OrderProducer producer) {
        this.producer = producer;
    }

    @PostMapping
    public String create(@RequestBody OrderRequest orderRequest) {
        producer.sendOrder(orderRequest);
        return "Order published to kafka";
    }
}
