package com.example.PoetryManagement.DTO;

public class VerseDTO {
	private Long UserId;
	private int verseId;
	private int poemId;
	private int verseNumber;
	private String verseText;
	private String poemTitle;

	public VerseDTO() {
	}

	public VerseDTO(int verseId, int poemId, int verseNumber, String verseText) {
		this.verseId = verseId;
		this.poemId = poemId;
		this.verseNumber = verseNumber;
		this.verseText = verseText;
	}

	public VerseDTO(int verseId, int poemId, int verseNumber, String verseText, String poemTitle) {
		this.verseId = verseId;
		this.poemId = poemId;
		this.verseNumber = verseNumber;
		this.verseText = verseText;
		this.poemTitle = poemTitle;
	}

	public int getVerseId() {
		return verseId;
	}

	public void setVerseId(int verseId) {
		this.verseId = verseId;
	}

	public int getPoemId() {
		return poemId;
	}

	public void setPoemId(int poemId) {
		this.poemId = poemId;
	}

	public int getVerseNumber() {
		return verseNumber;
	}

	public void setVerseNumber(int verseNumber) {
		this.verseNumber = verseNumber;
	}

	public String getVerseText() {
		return verseText;
	}

	public void setVerseText(String verseText) {
		this.verseText = verseText;
	}

	public String getPoemTitle() {
		return poemTitle;
	}

	public void setPoemTitle(String poemTitle) {
		this.poemTitle = poemTitle;
	}

	public void setUserId(Long userId) {
		this.UserId = userId;
	}

	public Long getUserId() {
		return UserId;
	}

}
