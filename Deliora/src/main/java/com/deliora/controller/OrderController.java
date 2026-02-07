package com.deliora.controller;

	import com.deliora.dto.CartDTO;
	import com.deliora.dto.CartItemDTO;
	import com.deliora.dto.OrderDTO;
	import com.deliora.model.Order;
	import com.deliora.model.OrderItem;
	import com.deliora.service.CartService;
	import com.deliora.service.OrderService;
	import jakarta.servlet.http.HttpSession;
	import org.springframework.beans.factory.annotation.Autowired;
	import org.springframework.http.ResponseEntity;
	import org.springframework.web.bind.annotation.*;

	import java.util.ArrayList;
	import java.util.HashMap;
	import java.util.List;
	import java.util.Map;

	@RestController
	@RequestMapping("/api/orders")
	@CrossOrigin(origins = "*")
	public class OrderController {
	    
	    @Autowired
	    private OrderService orderService;
	    
	    @Autowired
	    private CartService cartService;
	    
	    // POST create order
	    @PostMapping
	    public ResponseEntity<?> createOrder(@RequestBody OrderDTO orderDTO, HttpSession session) {
	        try {
	            // Get cart from session
	            CartDTO cart = (CartDTO) session.getAttribute("cart");
	            
	            if (cart == null || cart.getItems().isEmpty()) {
	                Map<String, Object> errorResponse = new HashMap<>();
	                errorResponse.put("success", false);
	                errorResponse.put("message", "Cart is empty");
	                return ResponseEntity.badRequest().body(errorResponse);
	            }
	            
	            // Create Order
	            Order order = new Order();
	            order.setUserId(orderDTO.getUserId() != null ? orderDTO.getUserId() : 0);
	            order.setRestaurantId(orderDTO.getRestaurantId());
	            order.setTotalAmount(orderDTO.getTotalAmount());
	            order.setStatus("Pending");
	            order.setPaymentMethod(orderDTO.getPaymentMethod());
	            order.setDeliveryAddress(orderDTO.getDeliveryAddress());
	            order.setCustomerName(orderDTO.getCustomerName());
	            order.setCustomerPhone(orderDTO.getCustomerPhone());
	            order.setCustomerEmail(orderDTO.getCustomerEmail());
	            order.setSpecialInstructions(orderDTO.getSpecialInstructions());
	            
	            // Create Order Items from Cart
	            List<OrderItem> orderItems = new ArrayList<>();
	            for (CartItemDTO cartItem : cart.getItems().values()) {
	                OrderItem orderItem = new OrderItem();
	                orderItem.setMenuId(cartItem.getMenuId());
	                orderItem.setQuantity(cartItem.getQuantity());
	                orderItem.setPrice(cartItem.getPrice());
	                orderItems.add(orderItem);
	            }
	            
	            // Save order
	            Order savedOrder = orderService.createOrder(order, orderItems);
	            
	            // Clear cart
	            session.setAttribute("cart", cartService.clearCart());
	            
	            // Response
	            Map<String, Object> response = new HashMap<>();
	            response.put("success", true);
	            response.put("message", "Order placed successfully");
	            response.put("orderId", savedOrder.getOrderId());
	            
	            return ResponseEntity.ok(response);
	            
	        } catch (Exception e) {
	            Map<String, Object> errorResponse = new HashMap<>();
	            errorResponse.put("success", false);
	            errorResponse.put("message", e.getMessage());
	            return ResponseEntity.badRequest().body(errorResponse);
	        }
	    }
	    
	    // GET order by ID
	    @GetMapping("/{orderId}")
	    public ResponseEntity<?> getOrderById(@PathVariable Integer orderId) {
	        return orderService.getOrderById(orderId)
	                .map(order -> {
	                    List<OrderItem> items = orderService.getOrderItems(orderId);
	                    
	                    Map<String, Object> response = new HashMap<>();
	                    response.put("order", order);
	                    response.put("items", items);
	                    
	                    return ResponseEntity.ok(response);
	                })
	                .orElse(ResponseEntity.notFound().build());
	    }
	    
	    // GET orders by user ID
	    @GetMapping("/user/{userId}")
	    public ResponseEntity<List<Order>> getOrdersByUserId(@PathVariable Integer userId) {
	        List<Order> orders = orderService.getOrdersByUserId(userId);
	        return ResponseEntity.ok(orders);
	    }
	    
	    // GET all orders
	    @GetMapping
	    public ResponseEntity<List<Order>> getAllOrders() {
	        List<Order> orders = orderService.getAllOrders();
	        return ResponseEntity.ok(orders);
	    }
	}
	
	
