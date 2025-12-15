package com.example.PoetryManagement.bl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.PoetryManagement.DAO.IDataAccessFacad;
import com.example.PoetryManagement.DAO.UserTable;
import com.example.PoetryManagement.DTO.PoemDTO;

@RestController
@CrossOrigin(origins = {
		"http://localhost:5173",
		"https://poetry-management-spring-boot.vercel.app"
})
@RequestMapping("/poems")
public class PoemBl {

	@Autowired
	private IDataAccessFacad dataAccessFacad;;



	@PostMapping("/addPoem")
	public ResponseEntity<?> addPoem(@RequestBody PoemDTO poem,@AuthenticationPrincipal String username) {
		 UserTable user = dataAccessFacad.findByUsername(username);
		 poem.setUserId(user.getId());
		boolean success = dataAccessFacad.addPoem(poem);
		if (success) {
			return ResponseEntity.ok("Poem added successfully");
		} else {
			return ResponseEntity.badRequest().body("Failed to add poem");
		}
	}

	@PutMapping("/updatePoem")
	public ResponseEntity<?> updatePoem(@RequestBody PoemDTO poem,@AuthenticationPrincipal String username) {
		 UserTable user = dataAccessFacad.findByUsername(username);
		 poem.setUserId(user.getId());
		boolean success = dataAccessFacad.updatePoem(poem);
		if (success) {
			return ResponseEntity.ok("Poem updated successfully");
		} else {
			return ResponseEntity.status(404).body("Poem not found or update failed");
		}
	}

	@DeleteMapping("/deletePoem/{poemId}")
	public ResponseEntity<?> deletePoem(@PathVariable int poemId,@AuthenticationPrincipal String username) {
		 UserTable user = dataAccessFacad.findByUsername(username);
		boolean success = dataAccessFacad.deletePoem(poemId,user.getId());
		if (success) {
			return ResponseEntity.ok("Poem deleted successfully");
		} else {
			return ResponseEntity.status(404).body("Poem not found");
		}
	}

	@GetMapping("/getPoems")
	public ResponseEntity<List<PoemDTO>> getPoems(@AuthenticationPrincipal String username) {
		 UserTable user = dataAccessFacad.findByUsername(username);
		return ResponseEntity.ok(dataAccessFacad.getPoems(user.getId()));
	}
}
