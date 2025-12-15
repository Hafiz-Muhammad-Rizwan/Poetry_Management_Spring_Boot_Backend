package com.example.PoetryManagement.DAO;

import java.util.List;
import java.sql.PreparedStatement;
import java.sql.Statement;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import com.example.PoetryManagement.DTO.VerseDTO;

@Repository
public class VerseDAO implements IVerseDAO {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public boolean addVerse(VerseDTO verse) {
        String query = "INSERT INTO Verse (poem_id, verse_text, verse_number, user_id) VALUES (?, ?, ?, ?)";
        
        KeyHolder keyHolder = new GeneratedKeyHolder();
        int rows = jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(query, Statement.RETURN_GENERATED_KEYS);
            ps.setInt(1, verse.getPoemId());
            ps.setString(2, verse.getVerseText());
            ps.setInt(3, verse.getVerseNumber());
            ps.setLong(4, verse.getUserId());
            return ps;
        }, keyHolder);
        
        if (rows > 0 && keyHolder.getKey() != null) {
            verse.setVerseId(keyHolder.getKey().intValue());
            return true;
        }
        return false;
    }

    @Override
    public boolean updateVerse(VerseDTO verse) {
        String query = "UPDATE Verse SET poem_id = ?, verse_text = ?, verse_number = ? WHERE verse_id = ? AND user_id = ?";
        int rows = jdbcTemplate.update(query,
                verse.getPoemId(),
                verse.getVerseText(),
                verse.getVerseNumber(),
                verse.getVerseId(),
                verse.getUserId()
        );
        return rows > 0;
    }

    @Override
    public boolean deleteVerse(int verseId, Long userId) {
        String query = "DELETE FROM Verse WHERE verse_id = ? AND user_id = ?";
        int rows = jdbcTemplate.update(query, verseId, userId);
        return rows > 0;
    }

    @Override
    public VerseDTO getVerseById(int verseId, Long userId) {
        String query = "SELECT * FROM Verse WHERE verse_id = ? AND user_id = ?";
        return jdbcTemplate.queryForObject(query, new Object[]{verseId, userId}, (rs, rowNum) -> {
            VerseDTO verse = new VerseDTO();
            verse.setVerseId(rs.getInt("verse_id"));
            verse.setPoemId(rs.getInt("poem_id"));
            verse.setVerseNumber(rs.getInt("verse_number"));
            verse.setVerseText(rs.getString("verse_text"));
            verse.setUserId(rs.getLong("user_id"));
            return verse;
        });
    }

    @Override
    public List<VerseDTO> getVersesByPoemId(int poemId, Long userId) {
        String query = "SELECT v.verse_id, v.poem_id, v.verse_number, v.verse_text, p.title AS poem_title " +
                       "FROM Verse v " +
                       "JOIN Poem p ON v.poem_id = p.poem_id " +
                       "WHERE v.poem_id = ? AND v.user_id = ?";

        return jdbcTemplate.query(query, new Object[]{poemId, userId}, (rs, rowNum) -> {
            VerseDTO verse = new VerseDTO();
            verse.setVerseId(rs.getInt("verse_id"));
            verse.setPoemId(rs.getInt("poem_id"));
            verse.setVerseNumber(rs.getInt("verse_number"));
            verse.setVerseText(rs.getString("verse_text"));
            verse.setPoemTitle(rs.getString("poem_title"));
            verse.setUserId(userId);
            return verse;
        });
    }

    @Override
    public List<VerseDTO> getVerses(Long userId) {
        String query = "SELECT v.verse_id, v.poem_id, v.verse_number, v.verse_text, p.title AS poem_title " +
                       "FROM Verse v " +
                       "JOIN Poem p ON v.poem_id = p.poem_id " +
                       "WHERE v.user_id = ?";

        return jdbcTemplate.query(query, new Object[]{userId}, (rs, rowNum) -> {
            VerseDTO verse = new VerseDTO();
            verse.setVerseId(rs.getInt("verse_id"));
            verse.setPoemId(rs.getInt("poem_id"));
            verse.setVerseNumber(rs.getInt("verse_number"));
            verse.setVerseText(rs.getString("verse_text"));
            verse.setPoemTitle(rs.getString("poem_title"));
            verse.setUserId(rs.getLong("user_id"));
            return verse;
        });
    }
}
