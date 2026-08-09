package com.Ecommerce.I.O_Store.Service;

import com.Ecommerce.I.O_Store.Entity.AuditLogEntity;
import com.Ecommerce.I.O_Store.Repository.AuditLogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AuditLogService {
    private final AuditLogRepository auditLogRepository;

    public void log(
            String action,
            String performedBy,
            String role) {

        AuditLogEntity log = AuditLogEntity.builder()
                        .action(action)
                        .performedBy(performedBy)
                        .role(role)
                        .timestamp(LocalDateTime.now())
                        .build();

        auditLogRepository.save(log);
    }
}
