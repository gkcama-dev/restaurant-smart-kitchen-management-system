package com.codexa.restauranterp.service.custom;

import com.codexa.restauranterp.entity.Order;
import com.codexa.restauranterp.entity.OrderAssignment;
import com.codexa.restauranterp.entity.Waiter;

import java.util.List;

public interface KitchenService {

    List<Order> getKitchenOrders();

    List<Waiter> getActiveWaiters();

    void assignWaiter(Long orderId,Long waiterId);

    List<OrderAssignment> getAssignments();

}
