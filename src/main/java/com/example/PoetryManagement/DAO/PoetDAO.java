package com.example.PoetryManagement.DAO;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.example.PoetryManagement.DTO.PoetDTO;

@Repository
public class PoetDAO implements IPoetDAO {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public boolean addPoet(PoetDTO poet) {
        String query = "INSERT INTO Poet (name, birth_year, death_year, biography, user_id) VALUES (?, ?, ?, ?, ?)";
        int rows = jdbcTemplate.update(query,
                poet.getName(),
                poet.getBirthYear(),
                poet.getDeathYear(),
                poet.getBiography(),
                poet.getUserId()
        );
        return rows > 0;
    }

    @Override
    public boolean updatePoet(PoetDTO poet) {
        String query = "UPDATE Poet SET name = ?, birth_year = ?, death_year = ?, biography = ? WHERE poet_id = ? AND user_id = ?";
        int rows = jdbcTemplate.update(query,
                poet.getName(),
                poet.getBirthYear(),
                poet.getDeathYear(),
                poet.getBiography(),
                poet.getPoetId(),
                poet.getUserId()
        );
        return rows > 0;
    }

    @Override
    public boolean deletePoet(int poetId, Long userId) {
        String query = "DELETE FROM Poet WHERE poet_id = ? AND user_id = ?";
        int rows = jdbcTemplate.update(query, poetId, userId);
        return rows > 0;
    }

    @Override
    public List<PoetDTO> getPoets(Long userId) {
        String query = "SELECT * FROM Poet WHERE user_id = ?";
        return jdbcTemplate.query(query, new Object[]{userId}, (rs, rowNum) -> {
            PoetDTO poet = new PoetDTO();
            poet.setPoetId(rs.getInt("poet_id"));
            poet.setName(rs.getString("name"));
            poet.setBirthYear(rs.getString("birth_year"));
            poet.setDeathYear(rs.getString("death_year"));
            poet.setBiography(rs.getString("biography"));
            poet.setUserId(rs.getLong("user_id"));
            return poet;
        });
    }
}
