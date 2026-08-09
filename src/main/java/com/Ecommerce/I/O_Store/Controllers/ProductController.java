package com.Ecommerce.I.O_Store.Controllers;
import com.Ecommerce.I.O_Store.DTO.ProductRequestDto;
import com.Ecommerce.I.O_Store.Entity.MerchantEntity;
import com.Ecommerce.I.O_Store.Entity.ProductEntity;
import com.Ecommerce.I.O_Store.Repository.MerchantRepository;
import com.Ecommerce.I.O_Store.Service.MerchantService;
import com.Ecommerce.I.O_Store.Service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/merchant/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;
    private final MerchantService merchantService;
    private final MerchantRepository merchantRepository;

    @PostMapping("/{merchantId}")
    public ResponseEntity<ProductEntity> addProduct(@PathVariable Long merchantId, @RequestBody ProductRequestDto dto) {

        MerchantEntity merchant = merchantRepository.findById(merchantId)
                        .orElseThrow(() -> new RuntimeException("Merchant not found"));

        ProductEntity product = productService.addProduct(dto, merchant);
        return ResponseEntity.ok(product);
    }

//    @GetMapping("/products")
//    public ResponseEntity<List<ProductEntity>> getProducts() {
//
//        MerchantEntity merchant = merchantService.getLoggedInMerchant();
//
//        return ResponseEntity.ok(productService.getMerchantProducts(merchant));
//    }

    @PutMapping("/{merchantId}/{productId}")
    public ResponseEntity<ProductEntity> updateProduct(
            @PathVariable Long merchantId,
            @PathVariable Long productId,
            @RequestBody ProductRequestDto dto) {

        MerchantEntity merchant = merchantRepository.findById(merchantId)
                        .orElseThrow(() ->
                                new RuntimeException("Merchant not found"));

        return ResponseEntity.ok(productService.updateProduct(productId, dto, merchant));
    }

    @DeleteMapping("/{merchantId}/{productId}")
    public ResponseEntity<String> deleteProduct(
            @PathVariable Long merchantId,
            @PathVariable Long productId) {

        MerchantEntity merchant = merchantRepository.findById(merchantId)
                        .orElseThrow(() ->
                                new RuntimeException("Merchant not found"));

        return ResponseEntity.ok(productService.deleteProduct(productId, merchant));
    }
}
