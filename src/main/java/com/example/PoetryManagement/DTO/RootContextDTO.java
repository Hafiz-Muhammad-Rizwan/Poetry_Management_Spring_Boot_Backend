package com.example.PoetryManagement.DTO;

public class RootContextDTO {

	private String poetName;
	private String poemTitle;
	private String bookTitle;
	private String rootText;

	public RootContextDTO() {}
	
	public String getPoetName() {
		return poetName;
	}

	public String getPoemTitle() {
		return poemTitle;
	}

	public String getBookTitle() {
		return bookTitle;
	}

	public String getRootText() {
		return rootText;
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
	public void setRootText(String rootText) {
		this.rootText = rootText;
	}

}
