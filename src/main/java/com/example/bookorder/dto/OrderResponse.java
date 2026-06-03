package com.example.bookorder.dto;

public class OrderResponse {

    private Long id;
    private String bookTitle;
    private String customerName;
    private Integer quantity;

    public OrderResponse(Long id, String bookTitle, String customerName, Integer quantity) {
        this.id = id;
        this.bookTitle = bookTitle;
        this.customerName = customerName;
        this.quantity = quantity;
    }

    public Long getId() {
        return id;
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