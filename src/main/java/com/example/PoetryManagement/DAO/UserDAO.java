package com.example.PoetryManagement.DAO;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.PoetryManagement.DTO.UserDTO;

@Repository
public class UserDAO implements IUserDAO {

    @Autowired
    private UserRepository userRepository;

    @Override
    public boolean checkByUsername(String username) {
        return userRepository.findByUsername(username).isPresent();
    }

    @Override
    public boolean validateUser(String username, String password) {
        return userRepository.findByUsername(username)
                .map(user -> user.getPassword().equals(password))
                .orElse(false);
    }

    @Override
    public boolean addUser(UserDTO dto) {
        try {
            UserTable user = new UserTable();
            user.setUsername(dto.getUsername());
            user.setPassword(dto.getPassword());

            userRepository.save(user);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public boolean updateUser(UserDTO dto) {
        Optional<UserTable> optional = userRepository.findByUsername(dto.getUsername());

        if (optional.isPresent()) {
            UserTable user = optional.get();
            user.setPassword(dto.getPassword());

            userRepository.save(user);
            return true;
        }
        return false;
    }

    @Override
    public boolean deleteUser(Long userId) {
        if (userRepository.existsById(userId)) {
            userRepository.deleteById(userId);
            return true;
        }
        return false;
    }

    @Override
    public List<UserDTO> getUsers() {
    	 List<UserTable> users = userRepository.findAll();

 	    return users.stream().map(user -> {
 	        UserDTO dto = new UserDTO();
 	        dto.setUsername(user.getUsername());
 	        dto.setPassword(user.getPassword()); 
 	        return dto;
 	    }).toList();
    }
    
    @Override
    public UserTable findByUsername(String username) {
		return userRepository.findByUsername(username).orElseThrow(() -> new RuntimeException("User not found"));
	}
}
