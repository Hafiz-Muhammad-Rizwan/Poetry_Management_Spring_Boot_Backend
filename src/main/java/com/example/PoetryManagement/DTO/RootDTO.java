package com.example.PoetryManagement.DTO;

public class RootDTO {

    private Long user_id;
    private int root_id;
    private String root_text;

    public RootDTO() {
    }

    public Long getUser_id() {
        return user_id;
    }

    public void setUser_id(Long user_id) {
        this.user_id = user_id;
    }

    public int getRoot_id() {
        return root_id;
    }

    public void setRoot_id(int root_id) {
        this.root_id = root_id;
    }

    public String getRoot_text() {
        return root_text;
    }

    public void setRoot_text(String root_text) {
        this.root_text = root_text;
    }
}
