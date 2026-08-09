package com.Ecommerce.I.O_Store.Service;

import com.Ecommerce.I.O_Store.DTO.ProductRequestDto;
import com.Ecommerce.I.O_Store.Entity.MerchantEntity;
import com.Ecommerce.I.O_Store.Entity.ProductEntity;
import com.Ecommerce.I.O_Store.Repository.ProductRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;

    @Transactional
    public ProductEntity addProduct(ProductRequestDto dto, MerchantEntity merchant) {

        ProductEntity product =
                ProductEntity.builder()
                        .name(dto.getName())
                        .description(dto.getDescription())
                        .category(dto.getCategory())
                        .brand(dto.getBrand())
                        .price(dto.getPrice())
                        .stock(dto.getStock())
                        .imageUrl(dto.getImageUrl())
                        .active(true)
                        .merchant(merchant)
                        .build();

        return productRepository.save(product);
    }
    public List<ProductEntity> getMerchantProducts(MerchantEntity merchant) {

        return productRepository.findByMerchant(merchant);
    }

    @Transactional
    public String deleteProduct(Long productId, MerchantEntity merchant) {

        ProductEntity product =
                productRepository.findById(productId)
                        .orElseThrow(() ->
                                new RuntimeException("Product not found"));

        if(!product.getMerchant().getId().equals(merchant.getId())) {
            throw new RuntimeException("You cannot delete another merchant's product");
        }

        productRepository.delete(product);
        return "Product deleted successfully";
    }

    @Transactional
    public ProductEntity updateProduct(
            Long productId,
            ProductRequestDto dto,
            MerchantEntity merchant) {

        ProductEntity product =
                productRepository.findById(productId)
                        .orElseThrow(() ->
                                new RuntimeException("Product not found"));

        if(!product.getMerchant()
                .getId()
                .equals(merchant.getId())) {

            throw new RuntimeException(
                    "You cannot update another merchant's product");
        }

        product.setName(dto.getName());
        product.setDescription(dto.getDescription());
        product.setCategory(dto.getCategory());
        product.setBrand(dto.getBrand());
        product.setPrice(dto.getPrice());
        product.setStock(dto.getStock());
        product.setImageUrl(dto.getImageUrl());

        return productRepository.save(product);
    }
    //for public APIs
    public List<ProductEntity> getAllProducts() {

        return productRepository.findAll()
                .stream()
                .filter(ProductEntity::getActive)
                .toList();
    }
    public ProductEntity getProductById(
            Long productId) {

        return productRepository.findById(productId)
                .orElseThrow(() ->
                        new RuntimeException("Product not found"));
    }
}
