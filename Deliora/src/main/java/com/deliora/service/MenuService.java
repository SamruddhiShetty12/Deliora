    package com.deliora.service;

	import com.deliora.model.Menu;
	import com.deliora.repository.MenuRepository;
	import org.springframework.beans.factory.annotation.Autowired;
	import org.springframework.stereotype.Service;
	import java.util.List;
	import java.util.Optional;

	@Service
	public class MenuService {
	    
	    @Autowired
	    private MenuRepository menuRepository;
	    
	    // Get all menu items
	    public List<Menu> getAllMenuItems() {
	        return menuRepository.findAll();
	    }
	    
	    // Get menu items by restaurant ID
	    public List<Menu> getMenuByRestaurantId(Integer restaurantId) {
	        return menuRepository.findByRestaurantId(restaurantId);
	    }
	    
	    // Get menu item by ID
	    public Optional<Menu> getMenuById(Integer id) {
	        return menuRepository.findById(id);
	    }
	    
	    // Add menu item
	    public Menu addMenuItem(Menu menu) {
	        return menuRepository.save(menu);
	    }
	    
	    // Update menu item
	    public Menu updateMenuItem(Menu menu) {
	        return menuRepository.save(menu);
	    }
	    
	    // Delete menu item
	    public void deleteMenuItem(Integer id) {
	        menuRepository.deleteById(id);
	    }
	}

