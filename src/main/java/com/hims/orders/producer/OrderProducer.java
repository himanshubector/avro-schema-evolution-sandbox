package com.hims.orders.producer;

import com.hims.orders.avro.Order;
import com.hims.orders.dto.OrderRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class OrderProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public OrderProducer(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendOrder(OrderRequest request) {

        Order order = Order.newBuilder()
                .setOrderId(request.getOrderId())
                .setCustomerId(request.getCustomerId())
                .setAmount(request.getAmount())
                .setCurrency(request.getCurrency())
                .setPaymentType(request.getPaymentType())
                .setCustomerCity(request.getCustomerCity())
                .build();

        kafkaTemplate.send("himsorders", order);

    }
}
