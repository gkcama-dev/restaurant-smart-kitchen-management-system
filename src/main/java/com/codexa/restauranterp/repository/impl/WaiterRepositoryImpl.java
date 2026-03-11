package com.codexa.restauranterp.repository.impl;

import com.codexa.restauranterp.entity.Waiter;
import com.codexa.restauranterp.repository.custom.WaiterRepository;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class WaiterRepositoryImpl implements WaiterRepository {

    private final JdbcTemplate jdbcTemplate;

    public WaiterRepositoryImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<Waiter> findActiveWaiters() {

        String sql = "SELECT * FROM waiters WHERE status='ACTIVE'";

        return jdbcTemplate.query(sql, (rs, rowNum) -> {

            Waiter waiter = new Waiter();

            waiter.setId(rs.getLong("id"));
            waiter.setName(rs.getString("name"));
            waiter.setStatus(rs.getString("status"));

            return waiter;

        });

    }
}
