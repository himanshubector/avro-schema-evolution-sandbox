package com.hims.orders.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderRequest {
    private String orderId;
    private String customerId;
    private long amount;
    private String currency;
    private String paymentType;
    private String customerCity;
}
