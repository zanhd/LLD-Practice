package org.example.repository;

import org.example.entity.Entity;
import org.example.enums.City;

import java.util.*;

public class Repository {
    public static class UserRepository {
        Map<UUID, Entity.UserEntity> store = new HashMap<>();

        private static UserRepository repository;
        private UserRepository() {}
        public static UserRepository getInstance() {
            return repository = Objects.isNull(repository) ? new UserRepository() : repository;
        }

        public Entity.UserEntity save(Entity.UserEntity entity) {
            entity.id = Objects.isNull(entity.id) ? UUID.randomUUID() : entity.id;
            store.put(entity.id, entity);
            return store.get(entity.id);
        }

        public Entity.UserEntity getUser(UUID id) {
            return store.get(id);
        }
    }

    public static class CartRepository {
        Map<UUID, Entity.CartEntity> store = new HashMap<>();

        private static CartRepository repository;
        private CartRepository() {}
        public static CartRepository getInstance() {
            return repository = Objects.isNull(repository) ? new CartRepository() : repository;
        }

        public Entity.CartEntity save(Entity.CartEntity entity) {
            entity.id = Objects.isNull(entity.id) ? UUID.randomUUID() : entity.id;
            store.put(entity.id, entity);
            return store.get(entity.id);
        }


        public Entity.CartEntity findByUser(UUID userId) {
            for (UUID cartId : store.keySet()) {
                if (store.get(cartId).userId == userId) {
                    return store.get(cartId);
                }
            }

            return null;
        }
    }

    public static class MenuRepository {
        Map<UUID, Entity.MenuEntity> store = new HashMap<>();

        private static MenuRepository repository;
        private MenuRepository() {}
        public static MenuRepository getInstance() {
            return repository = Objects.isNull(repository) ? new MenuRepository() : repository;
        }


        public Entity.MenuEntity save(Entity.MenuEntity entity) {
            entity.id = Objects.isNull(entity.id) ? UUID.randomUUID() : entity.id;
            store.put(entity.id, entity);
            return store.get(entity.id);
        }

        public Entity.MenuEntity getById(UUID id) {
            return store.get(id);
        }

        public Entity.MenuEntity findByRestaurantId(UUID restaurantId) {
            for (UUID menuId : store.keySet()) {
                if (store.get(menuId).restaurantId == restaurantId) {
                    return store.get(menuId);
                }
            }
            return null;
        }
    }

    public static class RestaurantRepository {
        Map<UUID, Entity.RestaurantEntity> store  = new HashMap<>();

        private static RestaurantRepository repository;
        private RestaurantRepository() {}
        public static RestaurantRepository getInstance() {
            return Objects.isNull(repository) ? new RestaurantRepository() : repository;
        }


        public Entity.RestaurantEntity save(Entity.RestaurantEntity entity) {
            entity.id = Objects.isNull(entity.id) ? UUID.randomUUID() : entity.id;
            store.put(entity.id, entity);
            return store.get(entity.id);
        }

        public Entity.RestaurantEntity getRestaurant(UUID id) {
            return store.get(id);
        }

        public List<Entity.RestaurantEntity> getRestaurants(City city) {
            List<Entity.RestaurantEntity> restaurants = new ArrayList<>();
            for (UUID id : store.keySet()) {
                if (store.get(id).city == city) {
                    restaurants.add(store.get(id));
                }
            }
            return restaurants;
        }
    }

    public static class OrderRepository {
        Map<UUID, Entity.OrderEntity> store = new HashMap<>();

        private static OrderRepository repository;
        private OrderRepository() {}
        public static OrderRepository getInstance() {
            return repository = Objects.isNull(repository) ? new OrderRepository() : repository;
        }

        public Entity.OrderEntity save(Entity.OrderEntity entity) {
            entity.id = Objects.isNull(entity.id) ? UUID.randomUUID() : entity.id;
            store.put(entity.id, entity);
            return store.get(entity.id);
        }

        public Entity.OrderEntity getById(UUID id) {
            return store.get(id);
        }
    }


}