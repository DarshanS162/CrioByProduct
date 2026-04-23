package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.OrderRequest;
import com.example.demo.entity.Order;

public interface OrderService {
    List<Order> getAllOrders();
    Order getOrderById(Long id);
    Order createOrder(OrderRequest orderRequest);
    void deleteOrder(Long id);
}

    

