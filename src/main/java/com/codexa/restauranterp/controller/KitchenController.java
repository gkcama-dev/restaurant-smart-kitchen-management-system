package com.codexa.restauranterp.controller;

import com.codexa.restauranterp.dto.AssignWaiterRequest;
import com.codexa.restauranterp.entity.Order;
import com.codexa.restauranterp.entity.OrderAssignment;
import com.codexa.restauranterp.entity.Waiter;
import com.codexa.restauranterp.service.custom.KitchenService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/kitchen")
public class KitchenController {

    private final KitchenService kitchenService;

    public KitchenController(KitchenService kitchenService) {
        this.kitchenService = kitchenService;
    }

    @GetMapping("/orders")
    public List<Order> getOrders() {
        return kitchenService.getKitchenOrders();
    }

    @GetMapping("/waiters")
    public List<Waiter> getWaiters() {
        return kitchenService.getActiveWaiters();
    }

    @PostMapping("/assign-waiter")
    public void assignWaiter(@RequestBody AssignWaiterRequest request) {
        kitchenService.assignWaiter(
                request.getOrderId(),
                request.getWaiterId());
    }

    @GetMapping("/assignments")
    public List<OrderAssignment> getAssignments(){

        return kitchenService.getAssignments();

    }

}
