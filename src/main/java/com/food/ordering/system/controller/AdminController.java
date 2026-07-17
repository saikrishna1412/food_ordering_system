package com.food.ordering.system.controller;

import com.food.ordering.system.dto.OrderResponse;
import com.food.ordering.system.entity.MenuItem;
import com.food.ordering.system.entity.Restaurant;
import com.food.ordering.system.exception.ResourceNotFoundException;
import com.food.ordering.system.repository.MenuItemRepository;
import com.food.ordering.system.repository.RestaurantRepository;
import com.food.ordering.system.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private OrderService orderService;

    @Autowired
    private RestaurantRepository restaurantRepository;

    @Autowired
    private MenuItemRepository menuItemRepository;

    // --- Order Management ---

    @GetMapping("/orders")
    public ResponseEntity<List<OrderResponse>> getAllOrders() {
        List<OrderResponse> orders = orderService.getAllOrders();
        return ResponseEntity.ok(orders);
    }

    @PutMapping("/orders/{id}/status")
    public ResponseEntity<OrderResponse> updateOrderStatus(
            @PathVariable Long id,
            @RequestParam String status) {
        OrderResponse response = orderService.updateOrderStatus(id, status);
        return ResponseEntity.ok(response);
    }

    // --- Restaurant Management ---

    @PostMapping("/restaurants")
    public ResponseEntity<Restaurant> createRestaurant(@RequestBody Restaurant restaurant) {
        Restaurant savedRestaurant = restaurantRepository.save(restaurant);
        return ResponseEntity.ok(savedRestaurant);
    }

    // --- Menu Item Management ---

    @PostMapping("/menu-items")
    public ResponseEntity<MenuItem> createMenuItem(
            @RequestParam Long restaurantId,
            @RequestBody MenuItem menuItem) {
        
        Restaurant restaurant = restaurantRepository.findById(restaurantId)
                .orElseThrow(() -> new ResourceNotFoundException("Restaurant not found with id " + restaurantId));
        
        menuItem.setRestaurant(restaurant);
        MenuItem savedItem = menuItemRepository.save(menuItem);
        return ResponseEntity.ok(savedItem);
    }

    @PutMapping("/menu-items/{id}")
    public ResponseEntity<MenuItem> updateMenuItem(
            @PathVariable Long id,
            @RequestBody MenuItem itemDetails) {
        
        MenuItem menuItem = menuItemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Menu item not found with id " + id));
        
        menuItem.setName(itemDetails.getName());
        menuItem.setDescription(itemDetails.getDescription());
        menuItem.setPrice(itemDetails.getPrice());
        menuItem.setImageUrl(itemDetails.getImageUrl());
        menuItem.setCategory(itemDetails.getCategory());
        menuItem.setIsAvailable(itemDetails.getIsAvailable());
        
        MenuItem updatedItem = menuItemRepository.save(menuItem);
        return ResponseEntity.ok(updatedItem);
    }

    @DeleteMapping("/menu-items/{id}")
    public ResponseEntity<Void> deleteMenuItem(@PathVariable Long id) {
        MenuItem menuItem = menuItemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Menu item not found with id " + id));
        
        menuItemRepository.delete(menuItem);
        return ResponseEntity.noContent().build();
    }
}
