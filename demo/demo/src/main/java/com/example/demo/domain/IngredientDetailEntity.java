package com.example.demo.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "ingredient_details")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class IngredientDetailEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String unit;
    private LocalDate expiryDate;
    private String origin;
    private Integer weightGrams;

    @ManyToOne
    @JoinColumn(name = "product_id")
    private ProductEntity product;
}