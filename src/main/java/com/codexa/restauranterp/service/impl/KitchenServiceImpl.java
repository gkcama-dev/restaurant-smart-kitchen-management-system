package com.codexa.restauranterp.service.impl;

import com.codexa.restauranterp.entity.Order;
import com.codexa.restauranterp.entity.OrderAssignment;
import com.codexa.restauranterp.entity.Waiter;
import com.codexa.restauranterp.repository.custom.OrderAssignmentRepository;
import com.codexa.restauranterp.repository.custom.OrderRepository;
import com.codexa.restauranterp.repository.custom.WaiterRepository;
import com.codexa.restauranterp.service.custom.KitchenService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class KitchenServiceImpl implements KitchenService {

    private final OrderRepository orderRepository;
    private final WaiterRepository waiterRepository;
    private final OrderAssignmentRepository orderAssignmentRepository;

    public KitchenServiceImpl(OrderRepository orderRepository, WaiterRepository waiterRepository, OrderAssignmentRepository orderAssignmentRepository) {
        this.orderRepository = orderRepository;
        this.waiterRepository = waiterRepository;
        this.orderAssignmentRepository = orderAssignmentRepository;
    }

    @Override
    public List<Order> getKitchenOrders() {
        return orderRepository.findReceivedOrders();
    }

    @Override
    public List<Waiter> getActiveWaiters() {
        return waiterRepository.findActiveWaiters();
    }

    @Override
    public void assignWaiter(Long orderId, Long waiterId) {

        orderAssignmentRepository.assignWaiter(orderId, waiterId);

        orderRepository.updateStatus(orderId, "READY");

    }

    @Override
    public List<OrderAssignment> getAssignments() {
        return orderAssignmentRepository.getAssignments();
    }
}
