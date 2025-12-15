package com.example.PoetryManagement.bl;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.PoetryManagement.DAO.IDataAccessFacad;
import com.example.PoetryManagement.DTO.UserDTO;

@RestController
@CrossOrigin(origins = {
		"http://localhost:5173",
		"https://poetry-management-spring-boot.vercel.app"
})
@RequestMapping("/users")
public class UserServices {

	@Autowired
	private IDataAccessFacad dataAccessFacad;
	@Autowired
	private JWTToken jwtUtil;
	
	@PostMapping("/Signup")
	public ResponseEntity<?> signup(@RequestBody UserDTO user) {
		System.out.println("Signup attempt for user: " + user.getUsername());
		boolean checkUserExists = dataAccessFacad.checkByUsername(user.getUsername());
		System.out.println("User exists? " + checkUserExists);
		
		if (checkUserExists) {
			return ResponseEntity.badRequest().body("Username already exists");
		}
		boolean success = dataAccessFacad.addUser(user);
		if (success) {
			return ResponseEntity.ok("User registered successfully");
		} else {
			return ResponseEntity.badRequest().body("Failed to register user");
		}
	}
	@PostMapping("/Login")
	public ResponseEntity<?> login(@RequestBody UserDTO user) {
		try {
			// Validate input
			if (user.getUsername() == null || user.getUsername().isEmpty()) {
				Map<String, String> error = new HashMap<>();
				error.put("error", "Username is required");
				return ResponseEntity.badRequest().body(error);
			}
			
			if (user.getPassword() == null || user.getPassword().isEmpty()) {
				Map<String, String> error = new HashMap<>();
				error.put("error", "Password is required");
				return ResponseEntity.badRequest().body(error);
			}
			
			boolean validCredentials = dataAccessFacad.validateUser(user.getUsername(), user.getPassword());
			if (validCredentials) {
				String token = jwtUtil.generateToken(user.getUsername());
				
				// Return token in JSON format
				Map<String, String> response = new HashMap<>();
				response.put("token", token);
				response.put("username", user.getUsername());
				response.put("message", "Login successful");
				
				return ResponseEntity.ok(response);
			} else {
				Map<String, String> error = new HashMap<>();
				error.put("error", "Invalid username or password");
				return ResponseEntity.status(401).body(error);
			}
		} catch (Exception e) {
			// Handle any unexpected errors
			System.err.println("Login error: " + e.getMessage());
			Map<String, String> error = new HashMap<>();
			error.put("error", "An error occurred during login. Please try again.");
			return ResponseEntity.status(500).body(error);
		}
	}
}
