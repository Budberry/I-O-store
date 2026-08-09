package com.Ecommerce.I.O_Store.Controllers;

import com.Ecommerce.I.O_Store.DTO.CreateAdminDto;
import com.Ecommerce.I.O_Store.Entity.AuditLogEntity;
import com.Ecommerce.I.O_Store.Entity.MerchantRequestEntity;
import com.Ecommerce.I.O_Store.Entity.OrderEntity;
import com.Ecommerce.I.O_Store.Entity.UserEntity;
import com.Ecommerce.I.O_Store.Service.AdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {

    private final AdminService adminService;

    @GetMapping("/merchant-requests")
    public ResponseEntity<List<MerchantRequestEntity>> getAllMerchantRequests() {
        return ResponseEntity.ok(adminService.getAllRequests());
    }

    @PutMapping("/merchant-request/{id}/approve")
    public String approve(@PathVariable Long id) {
        return adminService.approveMerchant(id);
    }

    @PutMapping("/merchant-request/{id}/reject")
    public String reject(@PathVariable Long id) {
        return adminService.rejectMerchant(id);
    }

    @GetMapping("/users")
    public ResponseEntity<List<UserEntity>> getAllUsers() {
        return ResponseEntity.ok(adminService.getAllUsers());
    }

    @GetMapping("/customers")
    public ResponseEntity<List<UserEntity>> getCustomers() {
        return ResponseEntity.ok(adminService.getCustomers());
    }

    @GetMapping("/merchants")
    public ResponseEntity<List<UserEntity>> getMerchants() {
        return ResponseEntity.ok(adminService.getMerchants());
    }

    @PutMapping("/users/{id}/suspend")
    public ResponseEntity<String> suspendUser(@PathVariable Long id) {

        String response = adminService.suspendUser(id);

        if(response.equals("User is already suspended")) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(response);
        }
        return ResponseEntity.ok(response);
    }

    @PutMapping("/users/{id}/activate")
    public ResponseEntity<String> activateUser(@PathVariable Long id) {

        String response = adminService.activateUser(id);

        if(response.equals("User is already active")) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(response);
        }
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/products/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable Long id) {
        return ResponseEntity.ok(adminService.deleteProduct(id));
    }

    @GetMapping("/orders")
    public ResponseEntity<List<OrderEntity>> getAllOrders() {
        return ResponseEntity.ok(adminService.getAllOrders());
    }

    @PostMapping("/create-admin")
    public ResponseEntity<String> createAdmin(@RequestBody CreateAdminDto dto) {
        return ResponseEntity.ok(adminService.createAdmin(dto));
    }

    @GetMapping("/audit-logs")
    public ResponseEntity<List<AuditLogEntity>> getLogs() {
        return ResponseEntity.ok(adminService.getLogs());
    }
}