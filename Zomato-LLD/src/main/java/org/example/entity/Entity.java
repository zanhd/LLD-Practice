package org.example.entity;

import org.example.enums.City;
import org.example.enums.OrderStatus;
import org.example.enums.PaymentStatus;
import org.example.orderState.OrderState;
import org.example.orderState.createdOrderState;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Entity {
    public static class UserEntity {
        public UUID id;
    }

    public static class CartEntity {
        public UUID id;
        public UUID userId;
        public List<MenuItem> menuItems;

        public CartEntity(UUID userId, List<MenuItem> menuItems) {
            this.userId = userId;
            this.menuItems = menuItems;
        }
    }

    public static class MenuEntity {
        public UUID id;
        public UUID restaurantId;
        public List<MenuItem> menuItems;

        public MenuEntity(UUID restaurantId) {
            this.restaurantId = restaurantId;
            this.menuItems = new ArrayList<>();
        }
    }

    public static class MenuItem {
        public UUID id;
        public UUID menuId;
        public long amount;

        public MenuItem(UUID menuId, long amount) {
            this.menuId = menuId;
            this.amount = amount;
        }
    }

    public static class PaymentEntity {
        public UUID id;
        public long amount;
        public PaymentStatus status;

        public PaymentEntity(long amount, PaymentStatus status) {
            this.amount = amount;
            this.status = status;
        }
    }

    public static class RestaurantEntity {
        public UUID id;
        public City city;

        public RestaurantEntity(City city) {
            this.city = city;
        }
    }

    public static class OrderEntity {
        public UUID id;
        public OrderState orderState;
        public List<MenuItem> menuItems;
        public PaymentEntity paymentEntity;

        public OrderEntity(PaymentEntity paymentEntity) {
            this.orderState = new createdOrderState();
            this.paymentEntity = paymentEntity;
        }
    }
}
