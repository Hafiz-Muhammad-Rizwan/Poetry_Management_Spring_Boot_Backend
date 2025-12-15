package com.example.PoetryManagement.DTO;

public class PoetDTO {
	private Long UserId;
	private int poetId;
    private String name;
    private String birthYear;
    private String deathYear;
    private String biography;

    public PoetDTO() {}
    public PoetDTO(int poetId, String name, String birthYear, String deathYear, String biography) {
        this.poetId = poetId; this.name = name; this.birthYear = birthYear; this.deathYear = deathYear; this.biography = biography;
    }
    public int getPoetId() { return poetId; }
    public void setPoetId(int poetId) { this.poetId = poetId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getBirthYear() { return birthYear; }
    public void setBirthYear(String birthYear) { this.birthYear = birthYear; }
    public String getDeathYear() { return deathYear; }
    public void setDeathYear(String deathYear) { this.deathYear = deathYear; }
    public String getBiography() { return biography; }
    public void setBiography(String biography) { this.biography = biography; }
    public void setUserId(Long userId) { this.UserId = userId; }
    public Long getUserId() { return UserId; }
}
