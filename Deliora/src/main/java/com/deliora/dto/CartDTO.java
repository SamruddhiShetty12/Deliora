package com.deliora.dto;

import java.util.HashMap;
import java.util.Map;

public class CartDTO {
    private Map<Integer, CartItemDTO> items = new HashMap<>();
    private Double totalPrice = 0.0;
    
    public CartDTO() {
    }
    
    public Map<Integer, CartItemDTO> getItems() {
        return items;
    }
    
    public void setItems(Map<Integer, CartItemDTO> items) {
        this.items = items;
    }
    
    public Double getTotalPrice() {
        return totalPrice;
    }
    
    public void setTotalPrice(Double totalPrice) {
        this.totalPrice = totalPrice;
    }
}