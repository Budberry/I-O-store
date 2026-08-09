package com.Ecommerce.I.O_Store.Repository;

import com.Ecommerce.I.O_Store.Entity.OrderItemEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository extends JpaRepository<OrderItemEntity, Long> {
}
