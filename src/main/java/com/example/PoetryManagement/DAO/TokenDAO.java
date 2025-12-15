package com.example.PoetryManagement.DAO;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import com.example.PoetryManagement.DTO.TokenContextDTO;
import com.example.PoetryManagement.DTO.TokenDTO;

@Repository
public class TokenDAO implements ITokenDAO {

	@Autowired
	private JdbcTemplate jdbcTemplate;
	
	@Override
	public boolean addToken(TokenDTO token) {
		String query = "INSERT INTO Token (token_text, normalized_token, segment, lemma_id, user_id) VALUES (?, ?, ?, ?, ?)";
		
		KeyHolder keyHolder = new GeneratedKeyHolder();
		int rows = jdbcTemplate.update(connection -> {
			PreparedStatement ps = connection.prepareStatement(query, Statement.RETURN_GENERATED_KEYS);
			ps.setString(1, token.getTokenText());
			ps.setString(2, token.getNormalizeToken());
			ps.setString(3, token.getSegment());
			ps.setInt(4, token.getLemmaId());
			ps.setLong(5, token.getUserId());
			return ps;
		}, keyHolder);
		
		if (rows > 0 && keyHolder.getKey() != null) {
			token.setTokenId(keyHolder.getKey().intValue());
			return true;
		}
		return false;
	}

	@Override
	public TokenDTO getTokenByTextAndLemma(String tokenText, int lemmaId, Long userId) {
		String query = "SELECT * FROM Token WHERE token_text = ? AND lemma_id = ? AND user_id = ?";
		try {
			return jdbcTemplate.queryForObject(query, new Object[]{tokenText, lemmaId, userId}, (rs, rowNum) -> {
				TokenDTO token = new TokenDTO();
				token.setTokenId(rs.getInt("token_id"));
				token.setTokenText(rs.getString("token_text"));
				token.setNormalizeToken(rs.getString("normalized_token"));
				token.setSegment(rs.getString("segment"));
				token.setLemmaId(rs.getInt("lemma_id"));
				token.setUserId(rs.getLong("user_id"));
				return token;
			});
		} catch (Exception e) {
			return null;
		}
	}

	@Override
	public List<TokenDTO> getTokensByVerseId(int verseId, Long userId) {
		String query = "SELECT t.* FROM Token t " +
					   "JOIN VerseTokens vt ON t.token_id = vt.token_id " +
					   "WHERE vt.verse_id = ? AND t.user_id = ? ORDER BY t.token_id";
		return jdbcTemplate.query(query, new Object[]{verseId, userId}, (rs, rowNum) -> {
			TokenDTO token = new TokenDTO();
			token.setTokenId(rs.getInt("token_id"));
			token.setTokenText(rs.getString("token_text"));
			token.setNormalizeToken(rs.getString("normalized_token"));
			token.setSegment(rs.getString("segment"));
			token.setLemmaId(rs.getInt("lemma_id"));
			token.setUserId(rs.getLong("user_id"));
			return token;
		});
	}

	@Override
	public List<TokenContextDTO> getTokensByUserId(Long userId) {

	    String sql = """
	        SELECT DISTINCT
	            t.token_text,
	            po.title AS poem_title,
	            b.title  AS book_title,
	            pt.name  AS poet_name
	        FROM Token t
	        JOIN VerseTokens vt ON vt.token_id = t.token_id
	        JOIN Verse v ON v.verse_id = vt.verse_id
	        JOIN Poem po ON po.poem_id = v.poem_id
	        JOIN Poet pt ON pt.poet_id = po.poet_id
	        LEFT JOIN Book b ON b.book_id = po.book_id
	        WHERE t.user_id = ?
	        ORDER BY t.token_text
	    """;

	    return jdbcTemplate.query(sql, new Object[]{userId}, (rs, rowNum) -> {
	        TokenContextDTO dto = new TokenContextDTO();
	        dto.setTokenText(rs.getString("token_text"));
	        dto.setPoemTitle(rs.getString("poem_title"));
	        dto.setBookTitle(rs.getString("book_title")); // may be null
	        dto.setPoetName(rs.getString("poet_name"));
	        return dto;
	    });
	}


	@Override
	public boolean linkTokenToVerse(int verseId, int tokenId) {
		String query = "INSERT IGNORE INTO VerseTokens (verse_id, token_id) VALUES (?, ?)";
		int rows = jdbcTemplate.update(query, verseId, tokenId);
		return rows > 0;
	}

}