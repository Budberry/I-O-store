package com.Ecommerce.I.O_Store.DTO;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductRequestDto {

    private String name;

    private String description;

    private String category;

    private String brand;

    private Double price;

    private Integer stock;

    private String imageUrl;
}
