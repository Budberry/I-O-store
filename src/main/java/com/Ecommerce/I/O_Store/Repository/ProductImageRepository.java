package com.Ecommerce.I.O_Store.Repository;

import com.Ecommerce.I.O_Store.Entity.ProductEntity;
import com.Ecommerce.I.O_Store.Entity.ProductImageEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductImageRepository extends JpaRepository<ProductImageEntity, Long> {

    List<ProductImageEntity>
    findByProduct(ProductEntity product);
}
