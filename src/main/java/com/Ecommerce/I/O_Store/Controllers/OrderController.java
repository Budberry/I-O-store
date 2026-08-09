package com.Ecommerce.I.O_Store.Controllers;

import com.Ecommerce.I.O_Store.Entity.OrderEntity;
import com.Ecommerce.I.O_Store.Service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/customer/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @GetMapping("/{customerId}")
    public ResponseEntity<List<OrderEntity>> getOrders(@PathVariable Long customerId) {

        return ResponseEntity.ok(orderService.getCustomerOrders(customerId));
    }
}
