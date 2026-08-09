package com.Ecommerce.I.O_Store.Service;

import com.Ecommerce.I.O_Store.Entity.OrderEntity;
import com.Ecommerce.I.O_Store.Entity.UserEntity;
import com.Ecommerce.I.O_Store.Repository.OrderRepository;
import com.Ecommerce.I.O_Store.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class OrderService {
    private final OrderRepository orderRepository;
    private final UserRepository userRepository;

    public List<OrderEntity> getCustomerOrders(Long customerId) {

        UserEntity customer = userRepository
                        .findById(customerId)
                        .orElseThrow();

        return orderRepository.findByCustomer(customer);
    }
}
