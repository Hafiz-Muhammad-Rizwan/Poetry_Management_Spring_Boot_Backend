package com.example.PoetryManagement.DAO;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.example.PoetryManagement.DTO.PoemDTO;

@Repository
public class PoemDAO implements IPoemDAO {

	@Autowired
	private JdbcTemplate jdbcTemplate;
	@Override
	public boolean addPoem(PoemDTO poem) {
		String query="Insert into Poem (title,poet_id,book_id,user_id) values(?,?,?,?)";
		int rows=jdbcTemplate.update(query,
				poem.getTitle(),
				poem.getPoetId(),
				poem.getBookId(),
				poem.getUserId()
				);
		return rows > 0;
	}
	
	@Override
	public boolean updatePoem(PoemDTO poem) {
		String query="Update Poem set title =? ,poet_id=?,book_id=? where poem_id=? AND user_id=?";
		int rows=jdbcTemplate.update(query,
				poem.getTitle(),
				poem.getPoetId(),
				poem.getBookId(),
				poem.getPoemId(),
				poem.getUserId()
				);
		return rows > 0;
	}
	
	@Override
	public boolean deletePoem(int poemId,Long userId) {
		String query="Delete From Poem where poem_id= ? AND user_id= ?";
		int rows = jdbcTemplate.update(query,poemId,userId);
		return rows > 0;
	}
	
	@Override
	public List<PoemDTO> getPoems(Long userId) {
	    String query = "SELECT * FROM Poem WHERE user_id = ?";
	    return jdbcTemplate.query(query, new Object[]{userId}, (rs, rowNum) -> {
	        PoemDTO poem = new PoemDTO();
	        poem.setPoemId(rs.getInt("poem_id"));
	        poem.setTitle(rs.getString("title"));
	        poem.setPoetId(rs.getInt("poet_id"));
	        poem.setBookId(rs.getInt("book_id"));
	        poem.setUserId(rs.getLong("user_id")); 
	        return poem;
	    });
	}
}
