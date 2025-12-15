package com.example.PoetryManagement.bl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.PoetryManagement.DAO.IDataAccessFacad;
import com.example.PoetryManagement.DTO.TokenContextDTO;
import com.example.PoetryManagement.DTO.TokenDTO;

@RestController
@RequestMapping("/tokens")
@CrossOrigin(origins = { "http://localhost:5173", "https://poetry-management-spring-boot.vercel.app" })
public class TokenSegment {

	@Autowired
	private IDataAccessFacad dataAccessFacad;

	@GetMapping("/getTokensByVerse/{verseId}")
	public List<TokenDTO> getTokensByVerseId(@PathVariable int verseId, @AuthenticationPrincipal String username)
	{
		Long userId=dataAccessFacad.findByUsername(username).getId();
		return dataAccessFacad.getTokensByVerseId(verseId, userId);
	}

	@GetMapping("/getTokens")
	public ResponseEntity<?> getTokensByUserId(@AuthenticationPrincipal String username)
	{
		Long userId=dataAccessFacad.findByUsername(username).getId();
		List<TokenContextDTO> tokens= dataAccessFacad.getTokensByUserId(userId);
		return ResponseEntity.ok(tokens);
	}
}
