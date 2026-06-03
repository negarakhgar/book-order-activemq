package com.example.bookorder.messaging;

import java.io.Serializable;

public class OrderCreatedMessage implements Serializable {

    private Long orderId;
    private String bookTitle;
    private String customerName;
    private Integer quantity;

    public OrderCreatedMessage() {
    }

    public OrderCreatedMessage(Long orderId, String bookTitle, String customerName, Integer quantity) {
        this.orderId = orderId;
        this.bookTitle = bookTitle;
        this.customerName = customerName;
        this.quantity = quantity;
    }

    public Long getOrderId() {
        return orderId;
    }

    public String getBookTitle() {
        return bookTitle;
    }

    public String getCustomerName() {
        return customerName;
    }

    public Integer getQuantity() {
        return quantity;
    }
}