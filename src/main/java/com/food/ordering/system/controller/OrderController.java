package com.food.ordering.system.controller;

import com.food.ordering.system.dto.OrderRequest;
import com.food.ordering.system.dto.OrderResponse;
import com.food.ordering.system.service.OrderService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping
    public ResponseEntity<OrderResponse> createOrder(
            @Valid @RequestBody OrderRequest request,
            HttpServletRequest servletRequest) {
        
        Long userId = (Long) servletRequest.getAttribute("userId");
        OrderResponse response = orderService.createOrder(userId, request);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<OrderResponse>> getUserOrders(HttpServletRequest servletRequest) {
        Long userId = (Long) servletRequest.getAttribute("userId");
        List<OrderResponse> responses = orderService.getUserOrders(userId);
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderResponse> getOrderById(
            @PathVariable Long id,
            HttpServletRequest servletRequest) {
        
        Long userId = (Long) servletRequest.getAttribute("userId");
        String role = (String) servletRequest.getAttribute("role");
        OrderResponse response = orderService.getOrderById(id, userId, role);
        return ResponseEntity.ok(response);
    }
}
