package com.example.PoetryManagement.DAO;

import java.util.List;

import com.example.PoetryManagement.DTO.PoetDTO;

public interface IPoetDAO {

	public boolean addPoet(PoetDTO poet);
	public boolean updatePoet(PoetDTO poet);
	public boolean deletePoet(int PoetId,Long UserId);
	public List<PoetDTO> getPoets(Long UserId);
}
