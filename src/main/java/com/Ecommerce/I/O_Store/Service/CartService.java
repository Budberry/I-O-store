package com.Ecommerce.I.O_Store.Service;

import com.Ecommerce.I.O_Store.DTO.AddToCartRequestDto;
import com.Ecommerce.I.O_Store.DTO.CheckoutRequestDto;
import com.Ecommerce.I.O_Store.Entity.*;
import com.Ecommerce.I.O_Store.Enums.OrderStatus;
import com.Ecommerce.I.O_Store.Repository.*;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@RequiredArgsConstructor
@Service
public class CartService {

    private final CartRepository cartRepository;
    private final ProductRepository productRepository;
    private final CartItemRepository cartItemRepository;
    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final UserRepository userRepository;
    private final NotificationService notificationService;

    @Transactional
    public String addToCart(AddToCartRequestDto dto) {

        CartEntity cart = cartRepository
                        .findBySessionId(dto.getSessionId())
                        .orElseGet(() -> {
                            CartEntity newCart = CartEntity.builder()
                                            .sessionId(dto.getSessionId())
                                            .build();
                            return cartRepository.save(newCart);
                        });

        ProductEntity product = productRepository
                        .findById(dto.getProductId())
                        .orElseThrow(() ->
                                new RuntimeException("Product not found"));

        CartItemEntity item = CartItemEntity.builder()
                        .cart(cart)
                        .product(product)
                        .quantity(dto.getQuantity())
                        .build();

        cartItemRepository.save(item);
        return "Product added to cart";
    }

    public List<CartItemEntity> getCart(String sessionId) {
        CartEntity cart = cartRepository
                        .findBySessionId(sessionId)
                        .orElseThrow();

        return cartItemRepository.findByCart(cart);
    }

    @Transactional
    public Long checkout(CheckoutRequestDto dto) {

        CartEntity cart = cartRepository
                .findBySessionId(dto.getSessionId())
                .orElseThrow(() ->
                        new RuntimeException("Cart not found"));

        UserEntity customer = userRepository
                .findById(dto.getCustomerId())
                .orElseThrow(() ->
                        new RuntimeException("Customer not found"));

        List<CartItemEntity> cartItems = cartItemRepository.findByCart(cart);

        double total = 0;

        for(CartItemEntity item : cartItems) {

            total += item.getProduct().getPrice() * item.getQuantity();
        }

        OrderEntity order =
                OrderEntity.builder()
                        .customer(customer)
                        .totalAmount(total)
                        .status(OrderStatus.PENDING)
                        .createdAt(LocalDateTime.now())
                        .build();

        order = orderRepository.save(order);

        for(CartItemEntity item : cartItems) {
            OrderItemEntity orderItem = OrderItemEntity.builder()
                    .order(order)
                    .product(item.getProduct())
                    .quantity(item.getQuantity())
                    .price(item.getProduct().getPrice())
                    .build();

            orderItemRepository.save(orderItem);
        }
        cartItemRepository.deleteAll(cartItems);

        notificationService.sendEmail(customer.getEmail(),
                "Order Placed",
                "Your order #" +
                        order.getId() +
                        " has been placed successfully."
        );

        return order.getId();
    }
}
