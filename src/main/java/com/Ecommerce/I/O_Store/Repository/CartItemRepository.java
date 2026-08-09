package com.Ecommerce.I.O_Store.Repository;

import com.Ecommerce.I.O_Store.Entity.CartEntity;
import com.Ecommerce.I.O_Store.Entity.CartItemEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CartItemRepository extends JpaRepository<CartItemEntity, Long> {
    List<CartItemEntity> findByCart(CartEntity cart);
}
