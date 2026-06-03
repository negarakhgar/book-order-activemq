package com.example.bookorder.messaging;

import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Service;

@Service
public class OrderProducer {

    public static final String ORDER_CREATED_QUEUE = "order-created-queue";

    private final JmsTemplate jmsTemplate;

    public OrderProducer(JmsTemplate jmsTemplate) {
        this.jmsTemplate = jmsTemplate;
    }

    public void sendOrderCreatedMessage(OrderCreatedMessage message) {
        jmsTemplate.convertAndSend(ORDER_CREATED_QUEUE, message);

        System.out.println(
                "Message sent to ActiveMQ: Order "
                        + message.getOrderId()
                        + " for "
                        + message.getCustomerName()
        );
    }
}