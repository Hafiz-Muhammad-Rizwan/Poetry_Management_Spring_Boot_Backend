package com.example.PoetryManagement.DAO;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.example.PoetryManagement.DTO.BookDTO;

@Repository
public class BookDAO implements IBookDAO {

	@Autowired
	private JdbcTemplate jdbcTemplate;

	@Override
	public boolean addBook(BookDTO book) {
		String query = "INSERT INTO Book (title,author,publication_year,genre,user_id) VALUES (?,?,?,?,?)";
		int rows=jdbcTemplate.update(query,
				book.getTitle(),
				book.getAuthor(),
				book.getPublicationYear(),
				book.getGenre(),
				book.getUserId()
				);
		return rows > 0;
	}
	@Override
	public boolean updateBook(BookDTO book) {
		String query = "UPDATE Book SET title=?, author=?, publication_year=?, genre=? WHERE book_id=? AND user_id=?";
		int rows=jdbcTemplate.update(query,
				book.getTitle(),
				book.getAuthor(),
				book.getPublicationYear(),
				book.getGenre(),
				book.getBookId(),
				book.getUserId()
				);
		return rows > 0;
	}
	@Override
	public boolean deleteBook(int BookId,Long userId) {
		String query="Delete From Book where book_id=? AND user_id= ?";
		int rows = jdbcTemplate.update(query,BookId,userId);
		return rows > 0;
	}
	@Override
	public List<BookDTO> getBooks(Long userId) {
	    String query = "SELECT * FROM Book where user_id= ?";

	    return jdbcTemplate.query(query, new Object[]{userId}, (rs, rowNum) -> {
	        BookDTO book = new BookDTO();
	        book.setBookId(rs.getInt("book_id"));
	        book.setTitle(rs.getString("title"));
	        book.setPublicationYear(rs.getInt("publication_year"));
	        book.setGenre(rs.getString("genre"));
	        book.setAuthor(rs.getString("author"));
	        book.setUserId(rs.getLong("user_id"));  // optional
	        return book;
	    });
	}
	
	
}
