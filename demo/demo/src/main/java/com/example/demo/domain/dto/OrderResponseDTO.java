package com.example.demo.domain.dto;


import com.example.demo.constant.OrderStatus;
import com.example.demo.domain.OrderDetailEntity;
import com.example.demo.domain.PaymentEntity;
import com.example.demo.domain.ShopEntity;
import com.example.demo.domain.UserEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class OrderResponseDTO {
    private Integer orderId;

    private BigDecimal totalAmount;

    private OrderStatus status;

    private String shippingAddress;
    private String note;

}
