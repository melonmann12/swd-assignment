package com.example.demo.service;


import com.example.demo.constant.OrderStatus;
import com.example.demo.domain.OrderEntity;
import com.example.demo.domain.dto.OrderRequestDTO;
import com.example.demo.domain.dto.OrderResponseDTO;
import com.example.demo.reposiitory.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository orderRepository;

    public OrderResponseDTO confirmedOrder(Integer orderId, OrderRequestDTO orderRequestDTO){
       OrderEntity currentOrder=this.orderRepository.findById(orderId).orElseThrow(()->new RuntimeException("Not found order"));
       currentOrder.setStatus(OrderStatus.valueOf(orderRequestDTO.getOrderStatus()));
       this.orderRepository.save(currentOrder);

       OrderResponseDTO orderResponseDTO = new OrderResponseDTO();
       orderResponseDTO.setOrderId(currentOrder.getOrderId());
       orderResponseDTO.setNote(currentOrder.getNote());
       orderResponseDTO.setShippingAddress(currentOrder.getShippingAddress());
       orderResponseDTO.setTotalAmount(currentOrder.getTotalAmount());
       orderResponseDTO.setStatus(currentOrder.getStatus());
       return orderResponseDTO;

    }

    public List<OrderResponseDTO> getAllOrders() {
        List<OrderEntity> orders = orderRepository.findAll();

        return orders.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public OrderResponseDTO convertToDTO(OrderEntity entity) {
        OrderResponseDTO dto = new OrderResponseDTO();
        dto.setOrderId(entity.getOrderId());
        dto.setNote(entity.getNote());
        dto.setShippingAddress(entity.getShippingAddress());
        dto.setTotalAmount(entity.getTotalAmount());
        dto.setStatus(entity.getStatus());
        // Có thể thêm các trường khác nếu cần
        return dto;
    }
}
