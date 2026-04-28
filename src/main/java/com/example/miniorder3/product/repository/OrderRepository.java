package com.example.miniorder3.product.repository;

import com.example.miniorder3.order.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order,Long> {
}
