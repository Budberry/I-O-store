package com.Ecommerce.I.O_Store.Repository;

import com.Ecommerce.I.O_Store.Entity.CartEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CartRepository extends JpaRepository<CartEntity, Long> {

    Optional<CartEntity> findBySessionId(String sessionId);
}
