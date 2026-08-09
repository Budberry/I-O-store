package com.Ecommerce.I.O_Store.Repository;

import com.Ecommerce.I.O_Store.Entity.MerchantRequestEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MerchantRequestRepository extends JpaRepository<MerchantRequestEntity, Long> {
    boolean existsByEmail(String email);

    boolean existsByMobile(String mobile);
}
