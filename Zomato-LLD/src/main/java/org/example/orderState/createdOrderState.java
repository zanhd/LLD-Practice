package org.example.orderState;

import org.example.entity.Entity;

public class createdOrderState extends OrderState {
    public void pickUpByDeliveryAgent(Entity.OrderEntity orderEntity) {
        orderEntity.orderState = new OutOfDeliveryOrderState();
        System.out.println("order picked by delivery agent");
    }
}
