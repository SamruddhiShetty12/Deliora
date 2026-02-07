package com.deliora.controller;

	import com.deliora.model.User;
	import com.deliora.service.UserService;
	import org.springframework.beans.factory.annotation.Autowired;
	import org.springframework.http.ResponseEntity;
	import org.springframework.web.bind.annotation.*;

	import java.util.HashMap;
	import java.util.Map;
	import java.util.Optional;

	@RestController
	@RequestMapping("/api/users")
	@CrossOrigin(origins = "*")
	public class UserController {
	    
	    @Autowired
	    private UserService userService;
	    
	    // POST register user
	    @PostMapping("/register")
	    public ResponseEntity<?> registerUser(@RequestBody User user) {
	        try {
	            User registeredUser = userService.registerUser(user);
	            
	            // Don't send password back
	            Map<String, Object> response = new HashMap<>();
	            response.put("success", true);
	            response.put("message", "User registered successfully");
	            response.put("userId", registeredUser.getUserId());
	            response.put("name", registeredUser.getName());
	            response.put("email", registeredUser.getEmail());
	            
	            return ResponseEntity.ok(response);
	        } catch (RuntimeException e) {
	            Map<String, Object> errorResponse = new HashMap<>();
	            errorResponse.put("success", false);
	            errorResponse.put("message", e.getMessage());
	            return ResponseEntity.badRequest().body(errorResponse);
	        }
	    }
	    
	    // POST login user
	    @PostMapping("/login")
	    public ResponseEntity<?> loginUser(@RequestBody Map<String, String> loginData) {
	        String email = loginData.get("email");
	        String password = loginData.get("password");
	        
	        Optional<User> userOpt = userService.loginUser(email, password);
	        
	        if (userOpt.isPresent()) {
	            User user = userOpt.get();
	            
	            // Don't send password back
	            Map<String, Object> response = new HashMap<>();
	            response.put("success", true);
	            response.put("message", "Login successful");
	            response.put("userId", user.getUserId());
	            response.put("name", user.getName());
	            response.put("email", user.getEmail());
	            response.put("phone", user.getPhone());
	            response.put("address", user.getAddress());
	            
	            return ResponseEntity.ok(response);
	        } else {
	            Map<String, Object> errorResponse = new HashMap<>();
	            errorResponse.put("success", false);
	            errorResponse.put("message", "Invalid email or password");
	            return ResponseEntity.badRequest().body(errorResponse);
	        }
	    }
	    
	    // GET user by ID
	    @GetMapping("/{id}")
	    public ResponseEntity<User> getUserById(@PathVariable Integer id) {
	        return userService.getUserById(id)
	                .map(ResponseEntity::ok)
	                .orElse(ResponseEntity.notFound().build());
	    }
	}

