package com.Ecommerce.I.O_Store.Entity;


import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "products")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(length = 3000)
    private String description;

    private String category;

    private String brand;

    private Double price;

    private Integer stock;

    private String imageUrl;

    @OneToMany
    private List<ProductImageEntity> images;

    private Boolean active;

    @ManyToOne
    @JoinColumn(name = "merchant_id")
    private MerchantEntity merchant;




}