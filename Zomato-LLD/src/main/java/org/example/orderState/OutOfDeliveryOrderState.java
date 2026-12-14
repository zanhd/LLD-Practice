package org.example.orderState;

import org.example.entity.Entity;

public class OutOfDeliveryOrderState extends OrderState{
    public void deliver(Entity.OrderEntity orderEntity) {
        orderEntity.orderState = new DeliveredOrderState();
        System.out.println("Order is Deliverd");
    }
}
