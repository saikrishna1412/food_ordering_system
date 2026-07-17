package com.food.ordering.system.service;

import com.food.ordering.system.dto.*;
import com.food.ordering.system.entity.*;
import com.food.ordering.system.exception.BadRequestException;
import com.food.ordering.system.exception.ResourceNotFoundException;
import com.food.ordering.system.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private OrderItemRepository orderItemRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RestaurantRepository restaurantRepository;

    @Autowired
    private MenuItemRepository menuItemRepository;

    @Transactional
    public OrderResponse createOrder(Long userId, OrderRequest request) {
        // 1. Fetch user and restaurant
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id " + userId));

        Restaurant restaurant = restaurantRepository.findById(request.getRestaurantId())
                .orElseThrow(() -> new ResourceNotFoundException("Restaurant not found with id " + request.getRestaurantId()));

        // 2. Create the base Order entity
        Order order = new Order();
        order.setUser(user);
        order.setRestaurant(restaurant);
        order.setDeliveryAddress(request.getDeliveryAddress());
        order.setStatus("PENDING");
        order.setTotalAmount(0.0); // Will update after calculating items

        Order savedOrder = orderRepository.save(order);

        double totalAmount = 0.0;
        List<OrderItem> savedItems = new ArrayList<>();

        // 3. Process each order item request
        for (OrderItemRequest itemReq : request.getItems()) {
            MenuItem menuItem = menuItemRepository.findById(itemReq.getMenuItemId())
                    .orElseThrow(() -> new ResourceNotFoundException("Menu item not found with id " + itemReq.getMenuItemId()));

            // Safety validation
            if (!menuItem.getRestaurant().getId().equals(restaurant.getId())) {
                throw new BadRequestException("Menu item " + menuItem.getName() + " does not belong to restaurant " + restaurant.getName());
            }

            if (!menuItem.getIsAvailable()) {
                throw new BadRequestException("Menu item " + menuItem.getName() + " is currently unavailable");
            }

            double itemTotal = menuItem.getPrice() * itemReq.getQuantity();
            totalAmount += itemTotal;

            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(savedOrder);
            orderItem.setMenuItem(menuItem);
            orderItem.setQuantity(itemReq.getQuantity());
            orderItem.setPrice(menuItem.getPrice()); // Snapshot unit price

            savedItems.add(orderItemRepository.save(orderItem));
        }

        // Add delivery fee
        totalAmount += restaurant.getDeliveryFee();
        savedOrder.setTotalAmount(totalAmount);
        orderRepository.save(savedOrder);

        return convertToResponse(savedOrder, savedItems);
    }

    @Transactional(readOnly = true)
    public List<OrderResponse> getUserOrders(Long userId) {
        List<Order> orders = orderRepository.findByUserIdOrderByCreatedAtDesc(userId);
        return orders.stream().map(this::convertToResponse).collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public OrderResponse getOrderById(Long orderId, Long userId, String role) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with id " + orderId));

        // Enforce ownership or admin checks
        if (!order.getUser().getId().equals(userId) && !"ADMIN".equalsIgnoreCase(role)) {
            throw new BadRequestException("You do not have permission to view this order.");
        }

        return convertToResponse(order);
    }

    @Transactional(readOnly = true)
    public List<OrderResponse> getAllOrders() {
        List<Order> orders = orderRepository.findAllByOrderByCreatedAtDesc();
        return orders.stream().map(this::convertToResponse).collect(Collectors.toList());
    }

    @Transactional
    public OrderResponse updateOrderStatus(Long orderId, String status) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with id " + orderId));

        String upperStatus = status.toUpperCase();
        // Validation of status enum
        if (!upperStatus.equals("PENDING") && !upperStatus.equals("PREPARING") &&
                !upperStatus.equals("OUT_FOR_DELIVERY") && !upperStatus.equals("DELIVERED") &&
                !upperStatus.equals("CANCELLED")) {
            throw new BadRequestException("Invalid order status: " + status);
        }

        order.setStatus(upperStatus);
        Order updatedOrder = orderRepository.save(order);
        return convertToResponse(updatedOrder);
    }

    // Helper conversion methods
    private OrderResponse convertToResponse(Order order) {
        List<OrderItem> items = orderItemRepository.findByOrderId(order.getId());
        return convertToResponse(order, items);
    }

    private OrderResponse convertToResponse(Order order, List<OrderItem> items) {
        List<OrderItemResponse> itemResponses = items.stream().map(item -> new OrderItemResponse(
                item.getId(),
                item.getMenuItem().getId(),
                item.getMenuItem().getName(),
                item.getPrice(),
                item.getQuantity(),
                item.getMenuItem().getImageUrl()
        )).collect(Collectors.toList());

        return new OrderResponse(
                order.getId(),
                order.getRestaurant().getId(),
                order.getRestaurant().getName(),
                order.getRestaurant().getImageUrl(),
                order.getStatus(),
                order.getTotalAmount(),
                order.getDeliveryAddress(),
                order.getCreatedAt(),
                itemResponses
        );
    }
}
