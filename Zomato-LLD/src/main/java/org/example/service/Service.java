package org.example.service;

import org.example.entity.Entity;
import org.example.enums.City;
import org.example.enums.OrderStatus;
import org.example.enums.PaymentMode;
import org.example.enums.PaymentStatus;
import org.example.repository.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

public class Service {
    public static class UserService {
        private final Repository.UserRepository userRepository;
        private final Repository.CartRepository cartRepository;

        private static UserService service;
        private UserService(Repository.UserRepository userRepository, Repository.CartRepository cartRepository) {
            this.userRepository = userRepository;
            this.cartRepository = cartRepository;
        }

        public static UserService getInstance() {
            return service = Objects.isNull(service) ? new UserService(Repository.UserRepository.getInstance(), Repository.CartRepository.getInstance()) : service;
        }

        // Note : create user and his/her Cart
        public Entity.UserEntity createUser(Entity.UserEntity request) {
            Entity.UserEntity userEntity = userRepository.save(request);
            Entity.CartEntity cartEntity = new Entity.CartEntity(userEntity.id, new ArrayList<>());
            cartRepository.save(cartEntity);
            return userEntity;
        }
    }

    public static class RestaurantService {
        private final Repository.RestaurantRepository repository;

        private static RestaurantService service;
        private RestaurantService(Repository.RestaurantRepository repository) {
            this.repository = repository;
        }
        public static RestaurantService getInstance() {
            return service = Objects.isNull(service) ? new RestaurantService(Repository.RestaurantRepository.getInstance()) : service;
        }

        public Entity.RestaurantEntity create(Entity.RestaurantEntity entity) {
            return repository.save(entity);
        }

        public List<Entity.RestaurantEntity> getRestaurants(City city) {
            return repository.getRestaurants(city);
        }
    }

    public static class MenuService {
        private final Repository.MenuRepository repository;

        private static MenuService service;
        private MenuService(Repository.MenuRepository repository) {
            this.repository = repository;
        }
        public static MenuService getInstance() {
            return service = Objects.isNull(service) ? new MenuService(Repository.MenuRepository.getInstance()) : service;
        }

        public Entity.MenuEntity createMenu(UUID restaurantId, Entity.MenuEntity entity) {
            entity.restaurantId = restaurantId;
            return repository.save(entity);
        }


        public Entity.MenuEntity getMenu(UUID restaurantId) {
            return repository.findByRestaurantId(restaurantId);
        }

        public Entity.MenuEntity addMenuItem(UUID menuId, Entity.MenuItem menuItem) {
            Entity.MenuEntity menuEntity = repository.getById(menuId);
            if (Objects.nonNull(menuEntity.menuItems)) {
                menuEntity.menuItems.add(menuItem);
            } else {
                menuEntity.menuItems = new ArrayList<>();
                menuEntity.menuItems.add(menuItem);
            }
            return repository.save(menuEntity);
        }
    }

    public static class CartService {
        private final Repository.CartRepository cartRepository;

        private static CartService service;
        private CartService(Repository.CartRepository cartRepository) {
            this.cartRepository = cartRepository;
        }

        public static CartService getInstance() {
            return service = Objects.isNull(service) ? new CartService(Repository.CartRepository.getInstance()) : service;
        }

        public Entity.CartEntity getCart(UUID userId) {
            return cartRepository.findByUser(userId);
        }

        public Entity.CartEntity addMenuItem(UUID userId, Entity.MenuItem menuItem) {
            Entity.CartEntity cartEntity = cartRepository.findByUser(userId);
            cartEntity.menuItems.add(menuItem);
            return cartRepository.save(cartEntity);
        }

        public long billAmount(UUID userId) {
            Entity.CartEntity cartEntity = cartRepository.findByUser(userId);
            long amount = 0;
            for (Entity.MenuItem menuItem : cartEntity.menuItems) {
                amount += menuItem.amount;
            }
            return amount;
        }

    }

    public interface PaymentService {
        Entity.PaymentEntity payment(Entity.PaymentEntity entity);
    }

    public static class UPIPaymentService implements PaymentService {
        private static UPIPaymentService service;
        private UPIPaymentService() {}
        public static UPIPaymentService getInstance() {
            return Objects.isNull(service) ? new UPIPaymentService() : service;
        }

        @Override
        public Entity.PaymentEntity payment(Entity.PaymentEntity entity) {
            entity.status = PaymentStatus.SUCCESS;
            return entity;
        }
    }

    public static class PaymentFactory {
        public static PaymentService getInstance(PaymentMode mode) throws UnsupportedOperationException {
            if (Objects.requireNonNull(mode) == PaymentMode.UPI) {
                return UPIPaymentService.getInstance();
            }
            throw new UnsupportedOperationException("Mode not supported");
        }
    }


    public static class OrderService {
        private final Repository.OrderRepository repository;
        private final Repository.CartRepository cartRepository;

        private static OrderService service;
        private OrderService(Repository.OrderRepository repository, Repository.CartRepository cartRepository) {
            this.repository = repository;
            this.cartRepository = cartRepository;
        }
        public static OrderService getInstance() {
            return service = Objects.isNull(service) ? new OrderService(Repository.OrderRepository.getInstance(), Repository.CartRepository.getInstance()) : service;
        }


        public Entity.OrderEntity createOrder(UUID userId, Entity.OrderEntity entity) {
            Entity.CartEntity cartEntity = cartRepository.findByUser(userId);

            // transfer the items from cart to order
            entity.menuItems = cartEntity.menuItems;
            cartEntity.menuItems = new ArrayList<>();

            cartRepository.save(cartEntity);
            return repository.save(entity);
        }

        public Entity.OrderEntity getOrder(UUID id) {
            return repository.getById(id);
        }
    }

}
