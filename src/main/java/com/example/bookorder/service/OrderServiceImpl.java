package com.example.bookorder.service;

import com.example.bookorder.dto.OrderRequest;
import com.example.bookorder.dto.OrderResponse;
import com.example.bookorder.exeptions.ResourceNotFoundException;
import com.example.bookorder.messaging.OrderCreatedMessage;
import com.example.bookorder.messaging.OrderProducer;
import com.example.bookorder.model.BookOrder;
import com.example.bookorder.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final OrderProducer orderProducer;

    public OrderServiceImpl(OrderRepository orderRepository, OrderProducer orderProducer) {
        this.orderRepository = orderRepository;
        this.orderProducer = orderProducer;
    }

    @Override
    public OrderResponse createOrder(OrderRequest request) {
        BookOrder order = new BookOrder(
                request.getBookTitle(),
                request.getCustomerName(),
                request.getQuantity()
        );

        BookOrder savedOrder = orderRepository.save(order);

        OrderCreatedMessage message = new OrderCreatedMessage(
                savedOrder.getId(),
                savedOrder.getBookTitle(),
                savedOrder.getCustomerName(),
                savedOrder.getQuantity()
        );

        orderProducer.sendOrderCreatedMessage(message);

        return mapToOrderResponse(savedOrder);
    }

    @Override
    public List<OrderResponse> getAllOrders() {
        return orderRepository.findAll()
                .stream()
                .map(this::mapToOrderResponse)
                .toList();
    }

    @Override
    public OrderResponse getOrderById(Long id) {
        BookOrder order = findOrderById(id);
        return mapToOrderResponse(order);
    }

    @Override
    public void deleteOrder(Long id) {
        BookOrder order = findOrderById(id);
        orderRepository.delete(order);
    }

    private BookOrder findOrderById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Order not found with id: " + id)
                );
    }

    private OrderResponse mapToOrderResponse(BookOrder order) {
        return new OrderResponse(
                order.getId(),
                order.getBookTitle(),
                order.getCustomerName(),
                order.getQuantity()
        );
    }
}