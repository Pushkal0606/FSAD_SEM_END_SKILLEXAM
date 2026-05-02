package com.klef.fsad.exam.service;

import com.klef.fsad.exam.model.Restaurant;
import com.klef.fsad.exam.repository.RestaurantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class RestaurantService {

    @Autowired
    private RestaurantRepository restaurantRepository;

    public Restaurant addRestaurant(Restaurant restaurant) {
        return restaurantRepository.save(restaurant);
    }

    public java.util.List<Restaurant> getAllRestaurants() {
        return restaurantRepository.findAll();
    }

    public Restaurant updateRestaurant(Long id, Restaurant updatedRestaurant) {
        Optional<Restaurant> existingOpt = restaurantRepository.findById(id);
        if (existingOpt.isPresent()) {
            Restaurant existing = existingOpt.get();
            if (updatedRestaurant.getName() != null) {
                existing.setName(updatedRestaurant.getName());
            }
            if (updatedRestaurant.getDate() != null) {
                existing.setDate(updatedRestaurant.getDate());
            }
            if (updatedRestaurant.getStatus() != null) {
                existing.setStatus(updatedRestaurant.getStatus());
            }
            if (updatedRestaurant.getHotelId() != null) {
                existing.setHotelId(updatedRestaurant.getHotelId());
            }
            return restaurantRepository.save(existing);
        }
        return null;
    }
}
