package com.Ecommerce.I.O_Store.Service;

import com.Ecommerce.I.O_Store.Entity.ProductEntity;
import com.Ecommerce.I.O_Store.Entity.ProductImageEntity;
import com.Ecommerce.I.O_Store.Repository.ProductImageRepository;
import com.Ecommerce.I.O_Store.Repository.ProductRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductImageService {

    private final ProductRepository productRepository;

    private final ProductImageRepository productImageRepository;

    @Value("${file.upload-dir}")
    private String uploadDir;

    public String uploadImage(Long productId, MultipartFile file) throws IOException {


        ProductEntity product = productRepository
                        .findById(productId)
                        .orElseThrow();

        String fileName = System.currentTimeMillis()
                        + "_"
                        + file.getOriginalFilename();

        Path path = Paths.get(uploadDir, fileName);

        Files.copy(
                file.getInputStream(),
                path,
                StandardCopyOption.REPLACE_EXISTING);

        ProductImageEntity image = ProductImageEntity.builder()
                        .imageName(fileName)
                        .imageUrl("/uploads/products/" + fileName)
                        .product(product)
                        .build();

        productImageRepository.save(image);
        return "Image uploaded";
    }

    public List<ProductImageEntity> getImages(Long productId) {

        ProductEntity product = productRepository
                        .findById(productId)
                        .orElseThrow();

        return productImageRepository.findByProduct(product);
    }

    @Transactional
    public String deleteImage(Long imageId) {

        ProductImageEntity image = productImageRepository
                        .findById(imageId)
                        .orElseThrow();

        productImageRepository.delete(image);
        return "Image deleted";
    }
}
