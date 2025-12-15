package com.example.PoetryManagement.bl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.PoetryManagement.DAO.IDataAccessFacad;
import com.example.PoetryManagement.DTO.LemmaContextDTO;

@RestController
@RequestMapping("/lemas")
@CrossOrigin(origins = {
		"http://localhost:5173",
		"https://poetry-management-spring-boot.vercel.app"
})
public class Lemabl {

	@Autowired
	private IDataAccessFacad dataAccessFacad;
	
	@GetMapping("/getAllLemas")
	public ResponseEntity<?> getAllLemas(@AuthenticationPrincipal String username) {
		try {
			Long userId = dataAccessFacad.findByUsername(username).getId();
			List<LemmaContextDTO> lemas = dataAccessFacad.getLemmasByUserId(userId);
			return ResponseEntity.ok(lemas);
		} catch (Exception e) {
			return ResponseEntity.status(500).body("Error retrieving lemas: " + e.getMessage());
		}
	}
}
