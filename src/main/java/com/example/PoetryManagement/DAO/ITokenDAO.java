package com.example.PoetryManagement.DAO;

import java.util.List;

import com.example.PoetryManagement.DTO.TokenContextDTO;
import com.example.PoetryManagement.DTO.TokenDTO;

public interface ITokenDAO {
	
	/**
	 * Add a new token to the database (used internally during verse analysis)
	 */
	boolean addToken(TokenDTO token);
	
	/**
	 * Get a token by its text and lemma ID (used to check if token exists before creating)
	 */
	TokenDTO getTokenByTextAndLemma(String tokenText, int lemmaId, Long userId);
	
	/**
	 * Get all tokens for a specific verse (for viewing)
	 */
	List<TokenDTO> getTokensByVerseId(int verseId, Long userId);
	
	/**
	 * Get all tokens for a specific user (for viewing)
	 */
	List<TokenContextDTO> getTokensByUserId(Long userId);
	
	/**
	 * Link a token to a verse in the VerseTokens table (used internally during analysis)
	 */
	boolean linkTokenToVerse(int verseId, int tokenId);
}
