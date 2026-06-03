package com.example.bookorder.service;

import com.example.bookorder.dto.OrderRequest;
import com.example.bookorder.dto.OrderResponse;

import java.util.List;

public interface OrderService {

    OrderResponse createOrder(OrderRequest request);

    List<OrderResponse> getAllOrders();

    OrderResponse getOrderById(Long id);

    void deleteOrder(Long id);
}