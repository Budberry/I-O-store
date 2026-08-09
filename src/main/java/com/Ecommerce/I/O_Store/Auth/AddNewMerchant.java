package com.Ecommerce.I.O_Store.Auth;

import com.Ecommerce.I.O_Store.DTO.MerchantRequestDto;

import com.Ecommerce.I.O_Store.Service.MerchantService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/merchant-request")
@RequiredArgsConstructor
public class AddNewMerchant {
    private final MerchantService merchantService;

    @PostMapping("/request")
    public ResponseEntity<String> submitRequest(@RequestBody MerchantRequestDto dto) {
        return ResponseEntity.ok(merchantService.submitRequest(dto));
    }
}
