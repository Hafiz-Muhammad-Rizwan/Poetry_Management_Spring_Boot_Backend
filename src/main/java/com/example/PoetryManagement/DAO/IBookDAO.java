package com.example.PoetryManagement.DAO;

import java.util.List;

import com.example.PoetryManagement.DTO.BookDTO;

public interface IBookDAO {

	public boolean addBook(BookDTO book);
	public boolean updateBook(BookDTO book);
	public boolean deleteBook(int bookId,Long userId);
	public List<BookDTO> getBooks(Long userId);
}
