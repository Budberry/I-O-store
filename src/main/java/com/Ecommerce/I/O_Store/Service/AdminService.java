package com.Ecommerce.I.O_Store.Service;

import com.Ecommerce.I.O_Store.DTO.CreateAdminDto;
import com.Ecommerce.I.O_Store.Entity.*;
import com.Ecommerce.I.O_Store.Enums.RequestStatus;
import com.Ecommerce.I.O_Store.Enums.Role;
import com.Ecommerce.I.O_Store.Repository.*;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AdminService {

    private final MerchantRequestRepository requestRepository;
    private final MerchantRepository merchantRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;
    private final AuditLogService auditLogService;
    private final AuditLogRepository auditLogRepository;
    private final NotificationService notificationService;

    private String email = "system";

    public List<MerchantRequestEntity> getAllRequests() {
        return requestRepository.findAll();
    }
    //Approve Merchant
    @Transactional
    public String approveMerchant(Long requestId) {
        MerchantRequestEntity request = requestRepository.findById(requestId)
                        .orElseThrow();

        request.setStatus(RequestStatus.APPROVED);

        UserEntity user = UserEntity.builder()
                        .name(request.getOwnerName())
                        .email(request.getEmail())
                        .mobile(request.getMobile())
                        .role(Role.MERCHANT)
                        .active(true)
                        .createdAt(LocalDateTime.now())
                        .build();

        userRepository.save(user);

//        UserEntity user = UserEntity.builder()
//                .name(request.getOwnerName())
//                .email(request.getEmail())
//                .mobile(request.getMobile())
//                .role(Role.MERCHANT)
//                .password(passwordEncoder.encode("merchant123"))
//                .active(true)
//                .createdAt(LocalDateTime.now())
//                .build();
//
//        userRepository.save(user);

        MerchantEntity merchant = MerchantEntity.builder()
                        .user(user)
                        .businessName(request.getBusinessName())
                        .gstNumber(request.getGstNumber())
                        .approvedAt(LocalDateTime.now())
                        .build();

        merchantRepository.save(merchant);
        requestRepository.save(request);

        auditLogService.log(
                "Merchant Approved",
                email,
                "ADMIN"
        );
        notificationService.sendEmail(
                request.getEmail(),
                "Merchant Approved",
                "Congratulations! Your merchant account has been approved."
        );
        return "Merchant Approved";
    }
    // Reject Merchant
    @Transactional
    public String rejectMerchant(Long requestId) {

        MerchantRequestEntity request =
                requestRepository
                        .findById(requestId)
                        .orElseThrow();

        request.setStatus(RequestStatus.REJECTED);
        requestRepository.save(request);

        auditLogService.log(
                "Merchant Rejected",
                email,
                "ADMIN"
        );

        return "Merchant Rejected";
    }

    public List<UserEntity> getAllUsers() {

        return userRepository.findAll();
    }

    public List<UserEntity> getCustomers() {
        return userRepository.findByRole(Role.CUSTOMER);
    }

    public List<UserEntity> getMerchants() {
        return userRepository.findByRole(Role.MERCHANT);
    }

    @Transactional
    public String suspendUser(Long userId) {

        UserEntity user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        if(Boolean.FALSE.equals(user.getActive())) {
            return "User is already suspended";
        }

        user.setActive(false);
        userRepository.save(user);

        auditLogService.log(
                "Merchant Suspended",
                email,
                "ADMIN"
        );

        return "User suspended successfully";
    }

    @Transactional
    public String activateUser(Long userId) {

        UserEntity user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        if(Boolean.TRUE.equals(user.getActive())) {
            return "User is already active";
        }

        user.setActive(true);
        userRepository.save(user);

        auditLogService.log(
                "Merchant Activated",
                email,
                "ADMIN"
        );

        return "User activated successfully";
    }

    @Transactional
    public String deleteProduct(Long productId) {
        ProductEntity product = productRepository.findById(productId)
                        .orElseThrow();

        productRepository.delete(product);

        auditLogService.log(
                "Product Deleted",
                email,
                "ADMIN"
        );

        return "Product Deleted";
    }

    public List<OrderEntity> getAllOrders() {

        return orderRepository.findAll();
    }

    @Transactional
    public String createAdmin(CreateAdminDto dto) {
        UserEntity admin = UserEntity.builder()
                        .name(dto.getName())
                        .email(dto.getEmail())
                        .password(passwordEncoder.encode(dto.getPassword()))
                        .role(Role.ADMIN)
                        .active(true)
                        .createdAt(LocalDateTime.now())
                        .build();

        userRepository.save(admin);

        auditLogService.log(
                "Admin Created",
                email,
                "SUPER ADMIN"
        );

        return "Admin Created";
    }

    public List<AuditLogEntity> getLogs() {

        return auditLogRepository.findAll();
    }

}
