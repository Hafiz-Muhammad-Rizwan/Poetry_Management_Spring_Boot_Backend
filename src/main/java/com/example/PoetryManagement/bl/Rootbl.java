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
import com.example.PoetryManagement.DAO.UserTable;
import com.example.PoetryManagement.DTO.RootContextDTO;

@RestController
@RequestMapping("/roots")
@CrossOrigin(origins = {
		"http://localhost:5173",
		"https://poetry-management-spring-boot.vercel.app"
})
public class Rootbl {

	@Autowired
	private IDataAccessFacad dataAccessFacad;
	@GetMapping("/getAllRoots")
	public ResponseEntity<?> getAllRoots(@AuthenticationPrincipal String username) {
		UserTable user = dataAccessFacad.findByUsername(username);
		List<RootContextDTO> roots = dataAccessFacad.getRootsByUserId(user.getId());
		return ResponseEntity.ok(roots);
	}
}
