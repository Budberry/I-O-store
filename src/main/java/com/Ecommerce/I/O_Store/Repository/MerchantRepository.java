package com.Ecommerce.I.O_Store.Repository;

import com.Ecommerce.I.O_Store.Entity.MerchantEntity;
import com.Ecommerce.I.O_Store.Entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MerchantRepository extends JpaRepository<MerchantEntity, Long> {
}
