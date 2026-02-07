package com.deliora.service;
import com.deliora.model.Restaurant;
import com.deliora.repository.RestaurantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class RestaurantService {
	  @Autowired
	    private RestaurantRepository restaurantRepository;
	    
	    // Get all restaurants
	    public List<Restaurant> getAllRestaurants() {
	        return restaurantRepository.findAll();
	    }
	    
	    // Get restaurant by ID
	    public Optional<Restaurant> getRestaurantById(Integer id) {
	        return restaurantRepository.findById(id);
	    }
	    
	    // Add restaurant
	    public Restaurant addRestaurant(Restaurant restaurant) {
	        return restaurantRepository.save(restaurant);
	    }
	    
	    // Update restaurant
	    public Restaurant updateRestaurant(Restaurant restaurant) {
	        return restaurantRepository.save(restaurant);
	    }
	    
	    // Delete restaurant
	    public void deleteRestaurant(Integer id) {
	        restaurantRepository.deleteById(id);
	    }
	}


