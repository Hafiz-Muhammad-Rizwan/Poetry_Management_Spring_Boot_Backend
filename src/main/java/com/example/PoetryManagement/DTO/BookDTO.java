package com.example.PoetryManagement.DTO;

public class BookDTO {

	private Long UserId;
	private int BookId;
	private String Title;
	private String Author;
	private int PublicationYear;
	private String Genre;

	public BookDTO() {
	}

	public BookDTO(int BookId, String Title, String Author, int PublicationYear, String Genre) {
		this.BookId = BookId;
		this.Title = Title;
		this.Author = Author;
		this.PublicationYear = PublicationYear;
		this.Genre = Genre;
	}

	public int getBookId() {
		return BookId;
	}

	public void setBookId(int BookId) {
		this.BookId = BookId;
	}

	public String getTitle() {
		return Title;
	}

	public void setTitle(String Title) {
		this.Title = Title;
	}

	public String getAuthor() {
		return Author;
	}

	public void setAuthor(String Author) {
		this.Author = Author;
	}

	public int getPublicationYear() {
		return PublicationYear;
	}

	public void setPublicationYear(int PublicationYear) {
		this.PublicationYear = PublicationYear;
	}

	public String getGenre() {
		return Genre;
	}

	public void setGenre(String Genre) {
		this.Genre = Genre;
	}
	public Long getUserId() {
		return UserId;
	}
	public void setUserId(Long userId) {
		UserId = userId;
	}
}
