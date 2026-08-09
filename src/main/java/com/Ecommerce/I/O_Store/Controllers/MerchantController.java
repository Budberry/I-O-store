package com.Ecommerce.I.O_Store.Controllers;

import com.Ecommerce.I.O_Store.DTO.MerchantRequestDto;
import com.Ecommerce.I.O_Store.Service.MerchantService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/merchant")
@RequiredArgsConstructor
public class MerchantController {
//    private final MerchantService merchantService;
//
//    @PostMapping("/request")
//    public ResponseEntity<String> submitRequest(@RequestBody MerchantRequestDto dto) {
//        return ResponseEntity.ok(merchantService.submitRequest(dto));
//    }
}