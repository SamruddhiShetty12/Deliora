package com.deliora.controller;

import com.deliora.model.Menu;
import com.deliora.service.MenuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/menu")
@CrossOrigin(origins = "*")
public class MenuController {
    
    @Autowired
    private MenuService menuService;
    
    // GET all menu items
    @GetMapping
    public ResponseEntity<List<Menu>> getAllMenuItems() {
        List<Menu> menuItems = menuService.getAllMenuItems();
        return ResponseEntity.ok(menuItems);
    }
    
    // GET menu items by restaurant ID
    @GetMapping("/restaurant/{restaurantId}")
    public ResponseEntity<List<Menu>> getMenuByRestaurant(@PathVariable Integer restaurantId) {
        List<Menu> menuItems = menuService.getMenuByRestaurantId(restaurantId);
        return ResponseEntity.ok(menuItems);
    }
    
    // GET menu item by ID
    @GetMapping("/{id}")
    public ResponseEntity<Menu> getMenuById(@PathVariable Integer id) {
        return menuService.getMenuById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    // POST create menu item
    @PostMapping
    public ResponseEntity<Menu> createMenuItem(@RequestBody Menu menu) {
        Menu savedMenu = menuService.addMenuItem(menu);
        return ResponseEntity.ok(savedMenu);
    }
    
    // PUT update menu item
    @PutMapping("/{id}")
    public ResponseEntity<Menu> updateMenuItem(@PathVariable Integer id, @RequestBody Menu menu) {
        menu.setId(id);
        Menu updatedMenu = menuService.updateMenuItem(menu);
        return ResponseEntity.ok(updatedMenu);
    }
    
    // DELETE menu item
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMenuItem(@PathVariable Integer id) {
        menuService.deleteMenuItem(id);
        return ResponseEntity.ok().build();
    }
}