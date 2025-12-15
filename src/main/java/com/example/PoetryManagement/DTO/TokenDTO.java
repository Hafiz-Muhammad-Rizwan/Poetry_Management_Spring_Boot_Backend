package com.example.PoetryManagement.DTO;

public class TokenDTO {

    private Long user_id;
    private int token_id;
    private int lemma_id;
    private String token_text;
    private String normalize_token;
    private String segment;

    public TokenDTO() {
    }

    public Long getUserId() {
        return user_id;
    }

    public void setUserId(Long user_id) {
        this.user_id = user_id;
    }

    public int getTokenId() {
        return token_id;
    }

    public void setTokenId(int token_id) {
        this.token_id = token_id;
    }

    public int getLemmaId() {
        return lemma_id;
    }

    public void setLemmaId(int lemma_id) {
        this.lemma_id = lemma_id;
    }

    public String getTokenText() {
        return token_text;
    }

    public void setTokenText(String token_text) {
        this.token_text = token_text;
    }

    public String getNormalizeToken() {
        return normalize_token;
    }

    public void setNormalizeToken(String normalize_token) {
        this.normalize_token = normalize_token;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }
}
