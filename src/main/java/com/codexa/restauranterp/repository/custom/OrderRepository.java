package com.codexa.restauranterp.repository.custom;

import com.codexa.restauranterp.entity.Order;

import java.util.List;

public interface OrderRepository {

    List<Order> findReceivedOrders();

    void updateStatus(Long orderId,String status);

}
