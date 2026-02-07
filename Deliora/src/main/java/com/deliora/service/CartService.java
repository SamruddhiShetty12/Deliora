package com.deliora.service;
	import com.deliora.dto.CartDTO;
	import com.deliora.dto.CartItemDTO;
	import com.deliora.model.Menu;
	import org.springframework.beans.factory.annotation.Autowired;
	import org.springframework.stereotype.Service;
	import java.util.HashMap;

	@Service
	public class CartService {
	    
	    @Autowired
	    private MenuService menuService;
	    
	    // Add item to cart
	    public CartDTO addItemToCart(CartDTO cart, Integer menuId, Integer quantity) {
	        if (cart == null) {
	            cart = new CartDTO();
	            cart.setItems(new HashMap<>());
	        }
	        
	        // Get menu item from database
	        Menu menu = menuService.getMenuById(menuId)
	            .orElseThrow(() -> new RuntimeException("Menu item not found"));
	        
	        // Check if item already in cart
	        if (cart.getItems().containsKey(menuId)) {
	            CartItemDTO existingItem = cart.getItems().get(menuId);
	            existingItem.setQuantity(existingItem.getQuantity() + quantity);
	        } else {
	            // Create new cart item
	            CartItemDTO cartItem = new CartItemDTO();
	            cartItem.setMenuId(menuId);
	            cartItem.setItemName(menu.getItemName());
	            cartItem.setPrice(menu.getPrice());
	            cartItem.setQuantity(quantity);
	            cart.getItems().put(menuId, cartItem);
	        }
	        
	        // Recalculate total
	        cart.setTotalPrice(calculateTotal(cart));
	        
	        return cart;
	    }
	    
	    // Update item quantity
	    public CartDTO updateItemQuantity(CartDTO cart, Integer menuId, Integer quantity) {
	        if (cart != null && cart.getItems().containsKey(menuId)) {
	            if (quantity <= 0) {
	                cart.getItems().remove(menuId);
	            } else {
	                CartItemDTO item = cart.getItems().get(menuId);
	                item.setQuantity(quantity);
	            }
	            cart.setTotalPrice(calculateTotal(cart));
	        }
	        return cart;
	    }
	    
	    // Remove item from cart
	    public CartDTO removeItemFromCart(CartDTO cart, Integer menuId) {
	        if (cart != null) {
	            cart.getItems().remove(menuId);
	            cart.setTotalPrice(calculateTotal(cart));
	        }
	        return cart;
	    }
	    
	    // Clear cart
	    public CartDTO clearCart() {
	        CartDTO cart = new CartDTO();
	        cart.setItems(new HashMap<>());
	        cart.setTotalPrice(0.0);
	        return cart;
	    }
	    
	    // Calculate total price
	    private Double calculateTotal(CartDTO cart) {
	        return cart.getItems().values().stream()
	            .mapToDouble(CartItemDTO::getSubtotal)
	            .sum();
	    }
	}

