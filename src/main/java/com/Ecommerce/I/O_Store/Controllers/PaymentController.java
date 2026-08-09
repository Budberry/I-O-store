package com.Ecommerce.I.O_Store.Controllers;

import com.Ecommerce.I.O_Store.DTO.PaymentRequestDto;
import com.Ecommerce.I.O_Store.Entity.PaymentEntity;
import com.Ecommerce.I.O_Store.Service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping("/create")
    public ResponseEntity<PaymentEntity> createPayment(@RequestBody PaymentRequestDto dto) {

        return ResponseEntity.ok(paymentService.createPayment(dto));
    }

    @PutMapping("/{paymentId}/success")
    public ResponseEntity<String> paymentSuccess(@PathVariable Long paymentId, @RequestParam String txnId) {

        return ResponseEntity.ok(paymentService.markPaymentSuccess(paymentId, txnId));
    }

    @PutMapping("/{paymentId}/failed")
    public ResponseEntity<String> paymentFailed(@PathVariable Long paymentId) {

        return ResponseEntity.ok(paymentService.markPaymentFailed(paymentId));
    }}
