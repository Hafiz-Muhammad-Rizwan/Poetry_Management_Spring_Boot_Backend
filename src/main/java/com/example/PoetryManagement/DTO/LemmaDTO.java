package com.example.PoetryManagement.DTO;

public class LemmaDTO {

	private Long user_id;
	private int root_id;
	private String lemma_id;
	private String lemma_text;

	public LemmaDTO() {
	}

	public Long getUser_id() {
		return user_id;
	}

	public void setUser_id(Long user_id) {
		this.user_id = user_id;
	}

	public String getLemma_id() {
		return lemma_id;
	}

	public void setLemma_id(String lemma_id) {
		this.lemma_id = lemma_id;
	}

	public String getLemma_text() {
		return lemma_text;
	}

	public void setLemma_text(String lemma_text) {
		this.lemma_text = lemma_text;
	}
	public int getRoot_id() {
		return root_id;
	}
	public void setRoot_id(int root_id) {
		this.root_id = root_id;
	}
}
