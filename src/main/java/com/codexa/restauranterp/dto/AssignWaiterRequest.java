package com.codexa.restauranterp.dto;


import lombok.Data;

@Data
public class AssignWaiterRequest {
    private Long orderId;
    private Long waiterId;
}
