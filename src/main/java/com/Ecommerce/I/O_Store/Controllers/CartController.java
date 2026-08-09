package com.Ecommerce.I.O_Store.Controllers;

import com.Ecommerce.I.O_Store.DTO.AddToCartRequestDto;
import com.Ecommerce.I.O_Store.DTO.CheckoutRequestDto;
import com.Ecommerce.I.O_Store.Entity.CartItemEntity;
import com.Ecommerce.I.O_Store.Service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cart")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;

    @PostMapping("/add")
    public ResponseEntity<String> addToCart(@RequestBody AddToCartRequestDto dto) {
        return ResponseEntity.ok(cartService.addToCart(dto));
    }

    @GetMapping("/{sessionId}")
    public ResponseEntity<List<CartItemEntity>> getCart(@PathVariable String sessionId) {
        return ResponseEntity.ok(cartService.getCart(sessionId));
    }

    @PostMapping("/checkout")
    public ResponseEntity<Long> checkout(@RequestBody CheckoutRequestDto dto) {

        return ResponseEntity.ok(cartService.checkout(dto));
    }
}
