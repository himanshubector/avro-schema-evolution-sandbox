package com.hims.orders.consumer;

import com.hims.orders.avro.Order;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class OrderConsumer {

    @KafkaListener(
            topics = "himsorders",
            groupId = "order-service-group"
    )
    public void consume(Order order) {

        log.info("Received Order (AVRO): {}", order);

        log.info("OrderId: " + order.getOrderId());
        log.info("CustomerId: " + order.getCustomerId());
        log.info("Amount: " + order.getAmount());
    }
}
