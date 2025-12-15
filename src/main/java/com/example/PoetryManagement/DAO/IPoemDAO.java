package com.example.PoetryManagement.DAO;

import java.util.List;

import com.example.PoetryManagement.DTO.BookDTO;
import com.example.PoetryManagement.DTO.PoemDTO;

public interface IPoemDAO {

	public boolean addPoem(PoemDTO poem);
	public boolean updatePoem(PoemDTO poem);
	public boolean deletePoem(int PoemId,Long UserId);
	public List<PoemDTO> getPoems(Long UserId);
}
