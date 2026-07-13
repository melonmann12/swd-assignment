package com.example.demo.controller;

import com.example.demo.domain.dto.OrderRequestDTO;
import com.example.demo.domain.dto.OrderResponseDTO;
import com.example.demo.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PutMapping("{id}")
    public OrderResponseDTO confirmOrder(@PathVariable("id") Integer id,
                                         @RequestBody OrderRequestDTO orderRequestDTO) {
        return this.orderService.confirmedOrder(id, orderRequestDTO);
    }

    @GetMapping
    public List<OrderResponseDTO> getAllOrders() {
        return orderService.getAllOrders();
    }

}