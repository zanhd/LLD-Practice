package org.example.orderState;

import org.example.entity.Entity;

public abstract class OrderState {

    public void pickUpByDeliveryAgent(Entity.OrderEntity orderEntity) {
        throw new UnsupportedOperationException("Agent can't pick order now");
    }

    public void deliver(Entity.OrderEntity orderEntity) {
        throw new UnsupportedOperationException("can't deliver order");
    }
}
