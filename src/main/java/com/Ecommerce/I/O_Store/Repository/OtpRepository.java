package com.Ecommerce.I.O_Store.Repository;

import com.Ecommerce.I.O_Store.Entity.OtpEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface OtpRepository extends JpaRepository<OtpEntity, Long> {

    Optional<OtpEntity> findByMobile(String mobile);
}
