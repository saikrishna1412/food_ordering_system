package com.food.ordering.system.service;

import com.food.ordering.system.entity.MenuItem;
import com.food.ordering.system.entity.Restaurant;
import com.food.ordering.system.exception.ResourceNotFoundException;
import com.food.ordering.system.repository.MenuItemRepository;
import com.food.ordering.system.repository.RestaurantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class RestaurantService {

    @Autowired
    private RestaurantRepository restaurantRepository;

    @Autowired
    private MenuItemRepository menuItemRepository;

    @Transactional(readOnly = true)
    public List<Restaurant> getAllRestaurants() {
        return restaurantRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Restaurant getRestaurantById(Long id) {
        return restaurantRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Restaurant not found with id " + id));
    }

    @Transactional(readOnly = true)
    public List<MenuItem> getRestaurantMenuItems(Long restaurantId) {
        // Confirm restaurant exists
        if (!restaurantRepository.existsById(restaurantId)) {
            throw new ResourceNotFoundException("Restaurant not found with id " + restaurantId);
        }
        return menuItemRepository.findByRestaurantIdAndIsAvailableTrue(restaurantId);
    }
}
