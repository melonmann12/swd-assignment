package com.example.demo.domain;

import com.example.demo.domain.ProductEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "equipment_details")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class EquipmentDetailEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private Integer warrantyPeriod;
    private String dimension;
    private String voltage;
    private BigDecimal weight;

    @ManyToOne
    @JoinColumn(name = "product_id")
    private ProductEntity product;
}