package com.example.foodorder.repository;

import com.example.foodorder.Keys.IdOrderDetail;
import com.example.foodorder.entities.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository extends JpaRepository<OrderItem, IdOrderDetail> {
}
