package com.eventDrivenArchitecture.EDA.consumer;

import com.eventDrivenArchitecture.EDA.orderService.OrderPlacedEvent;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class OrderConsumer {

    @RabbitListener(queues = "${rabbitmq.queue}")
    public void handleOrderPlaced(OrderPlacedEvent event) {
        // added delay to the consumer  to see the logs properly
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println("Processing order: " + event.getOrderId());
    }
}