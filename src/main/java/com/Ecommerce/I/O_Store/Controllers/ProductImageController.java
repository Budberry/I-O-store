package com.Ecommerce.I.O_Store.Controllers;

import com.Ecommerce.I.O_Store.Entity.ProductImageEntity;
import com.Ecommerce.I.O_Store.Service.ProductImageService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/merchant/images")
@RequiredArgsConstructor
public class ProductImageController {

    private final ProductImageService imageService;

    @PostMapping("/{productId}")
    public ResponseEntity<String> uploadImage(@PathVariable Long productId,
            @RequestParam("file")
            MultipartFile file)
            throws IOException {

        return ResponseEntity.ok(imageService.uploadImage(productId, file));
    }

    @GetMapping("/{productId}")
    public ResponseEntity<List<ProductImageEntity>> getImages(@PathVariable Long productId) {

        return ResponseEntity.ok(imageService.getImages(productId));
    }

    @DeleteMapping("/{imageId}")
    public ResponseEntity<String> deleteImage(@PathVariable Long imageId) {

        return ResponseEntity.ok(imageService.deleteImage(imageId));
    }
}
