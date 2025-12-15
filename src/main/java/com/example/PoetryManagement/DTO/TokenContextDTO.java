package com.example.PoetryManagement.DTO;

public class TokenContextDTO {

	private String tokenText;
	private String poemTitle;
	private String bookTitle;
	private String poetName;
	
	public TokenContextDTO() {}
	public String getTokenText() {
		return tokenText;
	}
	public void setTokenText(String tokenText) {
		this.tokenText = tokenText;
	}
	public String getPoemTitle() {
		return poemTitle;
	}
	public void setPoemTitle(String poemTitle) {
		this.poemTitle = poemTitle;
	}
	public String getBookTitle() {
		return bookTitle;
	}
	public void setBookTitle(String bookTitle) {
		this.bookTitle = bookTitle;
	}
	public String getPoetName() {
		return poetName;
	}
	public void setPoetName(String poetName) {
		this.poetName = poetName;
	}
}
