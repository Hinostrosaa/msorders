package com.example.ms_orders.repository;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.ms_orders.model.Order;

public interface OrderRepository extends JpaRepository<Order, Long>  {

  List<Order> findByCustomerContainingIgnoreCase(String customer);

}
