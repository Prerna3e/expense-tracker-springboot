package com.example.expensetracker.repository;

import com.example.expensetracker.model.Order;   // ✅ YOUR Order
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUserId(Long userId);
}
