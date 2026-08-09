package com.Ecommerce.I.O_Store.Service;

import com.Ecommerce.I.O_Store.DTO.MerchantRequestDto;
import com.Ecommerce.I.O_Store.Entity.MerchantRequestEntity;
import com.Ecommerce.I.O_Store.Enums.RequestStatus;
import com.Ecommerce.I.O_Store.Repository.MerchantRequestRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class MerchantService {

    private final MerchantRequestRepository requestRepository;

    public String submitRequest(MerchantRequestDto dto) {

        if(requestRepository.existsByEmail(dto.getEmail())) {
            throw new RuntimeException(
                    "Email already registered");
        }

        MerchantRequestEntity request =
                MerchantRequestEntity.builder()
                        .ownerName(dto.getOwnerName())
                        .businessName(dto.getBusinessName())
                        .email(dto.getEmail())
                        .mobile(dto.getMobile())
                        .gstNumber(dto.getGstNumber())
                        .status(RequestStatus.PENDING)
                        .createdAt(LocalDateTime.now())
                        .build();

        requestRepository.save(request);

        return "Request submitted successfully";
    }
}
