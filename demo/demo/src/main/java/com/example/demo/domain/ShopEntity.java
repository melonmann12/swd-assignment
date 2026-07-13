package com.example.demo.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "shops")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ShopEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer shopId;

    private String shopName;
    private String shopAddress;
    private String phone;

    @OneToMany(mappedBy = "shop")
    private List<ProductEntity> products = new ArrayList<>();

    @OneToMany(mappedBy = "shop")
    private List<OrderEntity> orders = new ArrayList<>();

    @OneToMany(mappedBy = "shop")
    private List<InventoryEntity> inventories = new ArrayList<>();
}