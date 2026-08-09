package com.Ecommerce.I.O_Store.Repository;

import com.Ecommerce.I.O_Store.Entity.AuditLogEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AuditLogRepository extends JpaRepository<AuditLogEntity, Long> {

}
