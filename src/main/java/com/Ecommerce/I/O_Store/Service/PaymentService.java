package com.Ecommerce.I.O_Store.Service;

import com.Ecommerce.I.O_Store.DTO.PaymentRequestDto;
import com.Ecommerce.I.O_Store.Entity.OrderEntity;
import com.Ecommerce.I.O_Store.Entity.PaymentEntity;
import com.Ecommerce.I.O_Store.Entity.UserEntity;
import com.Ecommerce.I.O_Store.Enums.OrderStatus;
import com.Ecommerce.I.O_Store.Enums.PaymentStatus;
import com.Ecommerce.I.O_Store.Repository.OrderRepository;
import com.Ecommerce.I.O_Store.Repository.PaymentRepository;
import com.Ecommerce.I.O_Store.Repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final OrderRepository orderRepository;
    private final NotificationService notificationService;
    private final UserRepository userRepository;

    public PaymentEntity createPayment(PaymentRequestDto dto) {

        OrderEntity order = orderRepository
                        .findById(dto.getOrderId())
                        .orElseThrow(() ->
                                new RuntimeException("Order not found"));

        UserEntity customer =
                userRepository
                        .findById(dto.getCustomerId())
                        .orElseThrow();

        PaymentEntity payment =
                PaymentEntity.builder()
                        .order(order)
                        .amount(order.getTotalAmount())
                        .paymentGateway(dto.getPaymentGateway())
                        .status(PaymentStatus.PENDING)
                        .createdAt(LocalDateTime.now())
                        .build();

        return paymentRepository.save(payment);
    }

    @Transactional
    public String markPaymentSuccess(Long paymentId, String transactionId) {

        PaymentEntity payment = paymentRepository
                        .findById(paymentId)
                        .orElseThrow();

        payment.setStatus(PaymentStatus.SUCCESS);

        payment.setTransactionId(transactionId);

        paymentRepository.save(payment);

        OrderEntity order = payment.getOrder();

        order.setStatus(OrderStatus.PAID);

        orderRepository.save(order);


        return "Payment Successful";
    }

    @Transactional
    public String markPaymentFailed(Long paymentId) {

        PaymentEntity payment = paymentRepository
                        .findById(paymentId)
                        .orElseThrow();

        payment.setStatus(PaymentStatus.FAILED);
        paymentRepository.save(payment);

        return "Payment Failed";
    }
}
