package com.example.PoetryManagement.DAO;

import java.util.List;

import com.example.PoetryManagement.DTO.UserDTO;

public interface IUserDAO {
	
	public boolean checkByUsername(String username);
	public boolean validateUser(String username, String password);
	public boolean addUser(UserDTO user);
	public boolean updateUser(UserDTO user);
	public boolean deleteUser(Long userId);
	public List<UserDTO> getUsers();
	public UserTable findByUsername(String username);
}
