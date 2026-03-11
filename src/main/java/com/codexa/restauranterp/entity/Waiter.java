package com.codexa.restauranterp.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Waiter {
    private Long id;
    private String name;
    private String status;
}
