package org.example;

import org.example.entity.Entity;
import org.example.enums.City;
import org.example.enums.PaymentMode;
import org.example.enums.PaymentStatus;
import org.example.service.Service;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Create User
        Entity.UserEntity userEntity = Service.UserService.getInstance().createUser(new Entity.UserEntity());
        // Create Restaurant
        Entity.RestaurantEntity restaurantEntity = Service.RestaurantService.getInstance().create(new Entity.RestaurantEntity(City.HYDERABAD));

        // Create Menu and add MenuItems
        Entity.MenuEntity menuEntity = Service.MenuService.getInstance().createMenu(restaurantEntity.id, new Entity.MenuEntity(restaurantEntity.id));
        for (int amount = 1; amount < 10; amount++) {
            Service.MenuService.getInstance().addMenuItem(menuEntity.id, new Entity.MenuItem(menuEntity.id, amount));
        }

        // User will add Items in Cart
        Service.CartService.getInstance().addMenuItem(userEntity.id, menuEntity.menuItems.getFirst());

        // User will do payment
        Entity.PaymentEntity paymentEntity = new Entity.PaymentEntity(Service.CartService.getInstance().billAmount(userEntity.id), PaymentStatus.PENDING);
        Entity.PaymentEntity paymentEntityResponse = Service.PaymentFactory.getInstance(PaymentMode.UPI).payment(paymentEntity);

        // if payment is successful, order will be created
        if (paymentEntityResponse.status == PaymentStatus.SUCCESS) {
            Entity.OrderEntity orderEntity = Service.OrderService.getInstance().createOrder(userEntity.id, new Entity.OrderEntity(paymentEntity));
            System.out.println("payment : " + orderEntity.paymentEntity.status);
            System.out.println("orderState : " + orderEntity.orderState.getClass().getSimpleName());

            // delivery agent will pick order
            Service.OrderService.getInstance().getOrder(orderEntity.id).orderState.pickUpByDeliveryAgent(orderEntity);
            System.out.println("orderState : " + orderEntity.orderState.getClass().getSimpleName());

            // once delivered, agent will mark it as delivered
            Service.OrderService.getInstance().getOrder(orderEntity.id).orderState.deliver(orderEntity);
            System.out.println("orderState : " + orderEntity.orderState.getClass().getSimpleName());
        }
    }
}