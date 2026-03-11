package com.codexa.restauranterp.repository.custom;

import com.codexa.restauranterp.entity.Waiter;

import java.util.List;

public interface WaiterRepository {

    List<Waiter> findActiveWaiters();

}
