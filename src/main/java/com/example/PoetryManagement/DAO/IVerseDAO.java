package com.example.PoetryManagement.DAO;

import java.util.List;

import com.example.PoetryManagement.DTO.VerseDTO;

public interface IVerseDAO {

	public boolean addVerse(VerseDTO verse);
	public boolean updateVerse(VerseDTO verse);
	public boolean deleteVerse(int verseId,Long UserId);
	public List<VerseDTO> getVerses(Long UserId);
	public VerseDTO getVerseById(int verseId,Long UserId);
	public List<VerseDTO>getVersesByPoemId(int PoemId,Long UserId);
}
