package com.example.PoetryManagement.DTO;

public class LemmaContextDTO {
	private String poetName;
	private String poemTitle;
	private String bookTitle;
	private String lemmaText;

	public LemmaContextDTO() {}
	
	public String getPoetName() {
		return poetName;
	}

	public String getPoemTitle() {
		return poemTitle;
	}

	public String getBookTitle() {
		return bookTitle;
	}

	public String getLemmaText() {
		return lemmaText;
	}
	public void setPoetName(String poetName) {
		this.poetName = poetName;
	}
	public void setPoemTitle(String poemTitle) {
		this.poemTitle = poemTitle;
	}
	public void setBookTitle(String bookTitle) {
		this.bookTitle = bookTitle;
	}
	public void setLemmaText(String lemmaText) {
		this.lemmaText = lemmaText;
	}


}
