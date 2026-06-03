package com.example.bookorder.messaging;

import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Service;

@Service
public class OrderConsumer {

    @JmsListener(destination = OrderProducer.ORDER_CREATED_QUEUE)
    public void receiveOrderCreatedMessage(OrderCreatedMessage message) {
        System.out.println(
                "Message received from ActiveMQ: "
                        + message.getCustomerName()
                        + " ordered "
                        + message.getQuantity()
                        + " copy/copies of "
                        + message.getBookTitle()
        );
    }
}