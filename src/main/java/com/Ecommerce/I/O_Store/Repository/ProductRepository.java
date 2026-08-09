package com.Ecommerce.I.O_Store.Repository;

import com.Ecommerce.I.O_Store.Entity.MerchantEntity;
import com.Ecommerce.I.O_Store.Entity.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<ProductEntity, Long> {

    List<ProductEntity> findByMerchant(MerchantEntity merchant);



}