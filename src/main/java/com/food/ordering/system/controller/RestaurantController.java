package com.food.ordering.system.controller;

import com.food.ordering.system.entity.MenuItem;
import com.food.ordering.system.entity.Restaurant;
import com.food.ordering.system.service.RestaurantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/restaurants")
public class RestaurantController {

    @Autowired
    private RestaurantService restaurantService;

    @GetMapping
    public ResponseEntity<List<Restaurant>> getAllRestaurants() {
        List<Restaurant> restaurants = restaurantService.getAllRestaurants();
        return ResponseEntity.ok(restaurants);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Restaurant> getRestaurantById(@PathVariable Long id) {
        Restaurant restaurant = restaurantService.getRestaurantById(id);
        return ResponseEntity.ok(restaurant);
    }

    @GetMapping("/{id}/menu")
    public ResponseEntity<List<MenuItem>> getRestaurantMenuItems(@PathVariable Long id) {
        List<MenuItem> menuItems = restaurantService.getRestaurantMenuItems(id);
        return ResponseEntity.ok(menuItems);
    }
}
