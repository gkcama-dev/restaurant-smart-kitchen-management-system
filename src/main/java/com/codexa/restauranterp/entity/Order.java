package com.codexa.restauranterp.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Order {
    private Long id;
    private Long tableId;
    private Long customerId;
    private String orderNumber;
    private String status;
    private Double totalAmount;
    private Double tax;
    private String paymentStatus;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

}
