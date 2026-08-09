package com.Ecommerce.I.O_Store.Repository;

import com.Ecommerce.I.O_Store.Entity.OrderEntity;
import com.Ecommerce.I.O_Store.Entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<OrderEntity, Long> {
    List<OrderEntity> findByCustomer(UserEntity customer);
}
