package com.example.PoetryManagement.DTO;

public class PoemDTO {
	private Long UserId;
	private int poemId;
	private String title;
	private int poetId;
	private int bookId;

	public PoemDTO() {
	}

	public PoemDTO(int poemId, String title, int poetId, int bookId) {
		this.poemId = poemId;
		this.title = title;
		this.poetId = poetId;
		this.bookId = bookId;
	}

	public int getPoemId() {
		return poemId;
	}

	public void setPoemId(int poemId) {
		this.poemId = poemId;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public int getPoetId() {
		return poetId;
	}

	public void setPoetId(int poetId) {
		this.poetId = poetId;
	}

	public int getBookId() {
		return bookId;
	}

	public void setBookId(int bookId) {
		this.bookId = bookId;
	}

	public void setUserId(Long userId) {
		this.UserId = userId;
	}

	public Long getUserId() {
		return UserId;
	}

}
