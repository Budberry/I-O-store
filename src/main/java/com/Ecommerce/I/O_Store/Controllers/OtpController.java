package com.Ecommerce.I.O_Store.Controllers;

import com.Ecommerce.I.O_Store.DTO.SendOtpRequestDto;
import com.Ecommerce.I.O_Store.DTO.VerifyOtpRequestDto;
import com.Ecommerce.I.O_Store.Service.OtpService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/otp")
@RequiredArgsConstructor
public class OtpController {

    private final OtpService otpService;

    @PostMapping("/send")
    public ResponseEntity<String> sendOtp(@RequestBody SendOtpRequestDto dto) {

        return ResponseEntity.ok(
                otpService.sendOtp(dto.getMobile()));
    }

    @PostMapping("/verify")
    public ResponseEntity<String> verifyOtp(@RequestBody VerifyOtpRequestDto dto) {

        return ResponseEntity.ok(
                otpService.verifyOtp(dto));
    }
}
