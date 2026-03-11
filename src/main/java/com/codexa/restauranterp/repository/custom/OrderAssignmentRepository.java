package com.codexa.restauranterp.repository.custom;

import com.codexa.restauranterp.entity.OrderAssignment;

import java.util.List;

public interface OrderAssignmentRepository {

    void assignWaiter(Long orderId, Long waiterId);

    List<OrderAssignment> getAssignments();

}
