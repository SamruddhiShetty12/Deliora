package com.deliora.controller;

import com.deliora.dto.CartDTO;
import com.deliora.service.CartService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/cart")
@CrossOrigin(origins = "*")
public class CartController {
    
    @Autowired
    private CartService cartService;
    
    // GET cart
    @GetMapping
    public ResponseEntity<CartDTO> getCart(HttpSession session) {
        CartDTO cart = (CartDTO) session.getAttribute("cart");
        if (cart == null) {
            cart = new CartDTO();
        }
        return ResponseEntity.ok(cart);
    }
    
    // POST add item to cart
    @PostMapping("/add")
    public ResponseEntity<CartDTO> addToCart(@RequestBody Map<String, Integer> request, HttpSession session) {
        Integer menuId = request.get("menuId");
        Integer quantity = request.get("quantity");
        
        CartDTO cart = (CartDTO) session.getAttribute("cart");
        cart = cartService.addItemToCart(cart, menuId, quantity);
        session.setAttribute("cart", cart);
        
        return ResponseEntity.ok(cart);
    }
    
    // PUT update item quantity
    @PutMapping("/update")
    public ResponseEntity<CartDTO> updateCart(@RequestBody Map<String, Integer> request, HttpSession session) {
        Integer menuId = request.get("menuId");
        Integer quantity = request.get("quantity");
        
        CartDTO cart = (CartDTO) session.getAttribute("cart");
        cart = cartService.updateItemQuantity(cart, menuId, quantity);
        session.setAttribute("cart", cart);
        
        return ResponseEntity.ok(cart);
    }
    
    // DELETE remove item from cart
    @DeleteMapping("/remove/{menuId}")
    public ResponseEntity<CartDTO> removeFromCart(@PathVariable Integer menuId, HttpSession session) {
        CartDTO cart = (CartDTO) session.getAttribute("cart");
        cart = cartService.removeItemFromCart(cart, menuId);
        session.setAttribute("cart", cart);
        
        return ResponseEntity.ok(cart);
    }
    
    // DELETE clear cart
    @DeleteMapping("/clear")
    public ResponseEntity<CartDTO> clearCart(HttpSession session) {
        CartDTO cart = cartService.clearCart();
        session.setAttribute("cart", cart);
        return ResponseEntity.ok(cart);
    }
}