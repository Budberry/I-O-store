package com.Ecommerce.I.O_Store.Service;

import com.Ecommerce.I.O_Store.DTO.VerifyOtpRequestDto;
import com.Ecommerce.I.O_Store.Entity.OtpEntity;
import com.Ecommerce.I.O_Store.Entity.UserEntity;
import com.Ecommerce.I.O_Store.Repository.OtpRepository;
import com.Ecommerce.I.O_Store.Repository.UserRepository;
import com.Ecommerce.I.O_Store.Security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class OtpService {

    private final OtpRepository otpRepository;
    private final UserRepository userRepository;
    private final JwtService jwtService;

    public String sendOtp(String mobile) {

        String otp = String.valueOf(100000 + new Random().nextInt(900000));

        OtpEntity otpEntity = otpRepository
                        .findByMobile(mobile)
                        .orElse(new OtpEntity());

        otpEntity.setMobile(mobile);
        otpEntity.setOtp(otp);

        otpEntity.setExpiryTime(LocalDateTime.now().plusMinutes(5));

        otpRepository.save(otpEntity);
        System.out.println("OTP : " + otp);

        return "OTP Sent";
    }

    public String verifyOtp(VerifyOtpRequestDto dto) {

        OtpEntity otpEntity = otpRepository
                        .findByMobile(dto.getMobile())
                        .orElseThrow(() ->
                                new RuntimeException("OTP not found"));

        if(LocalDateTime.now()
                .isAfter(otpEntity.getExpiryTime())) {

            throw new RuntimeException("OTP Expired");
        }

        if(!otpEntity.getOtp()
                .equals(dto.getOtp())) {

            throw new RuntimeException("Invalid OTP");
        }

        UserEntity user =
                userRepository
                        .findByMobile(dto.getMobile())
                        .orElseThrow(() ->
                                new RuntimeException("User not found"));

        return jwtService.generateToken(user);
    }
}
