package com.example.PoetryManagement.DAO;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import com.example.PoetryManagement.DTO.LemmaContextDTO;
import com.example.PoetryManagement.DTO.LemmaDTO;

@Repository
public class LemmaDAO implements ILemmaDAO {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public boolean addLemma(LemmaDTO lemma) {
        String query = "INSERT INTO Lemma (lemma_text, root_id, user_id) VALUES (?, ?, ?)";
        
        KeyHolder keyHolder = new GeneratedKeyHolder();
        int rows = jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(query, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, lemma.getLemma_text());
            ps.setInt(2, lemma.getRoot_id());
            ps.setLong(3, lemma.getUser_id());
            return ps;
        }, keyHolder);
        
        if (rows > 0 && keyHolder.getKey() != null) {
            lemma.setLemma_id(String.valueOf(keyHolder.getKey().intValue()));
            return true;
        }
        return false;
    }

    @Override
    public LemmaDTO getLemmaById(int lemmaId) {
        String query = "SELECT l.*, r.root_text FROM Lemma l " +
                       "JOIN Root r ON l.root_id = r.root_id " +
                       "WHERE l.lemma_id = ?";
        
        try {
            return jdbcTemplate.queryForObject(query, new Object[]{lemmaId}, (rs, rowNum) -> {
                LemmaDTO lemma = new LemmaDTO();
                lemma.setLemma_id(String.valueOf(rs.getInt("lemma_id")));
                lemma.setLemma_text(rs.getString("lemma_text"));
                lemma.setRoot_id(rs.getInt("root_id"));
                lemma.setUser_id(rs.getLong("user_id"));
                return lemma;
            });
        } catch (Exception e) {
            return null;
        }
    }

    @Override
    public LemmaDTO getLemmaByTextAndRoot(String lemmaText, int rootId, Long userId) {
        String query = "SELECT * FROM Lemma WHERE lemma_text = ? AND root_id = ? AND user_id = ?";
        
        try {
            return jdbcTemplate.queryForObject(query, new Object[]{lemmaText, rootId, userId}, (rs, rowNum) -> {
                LemmaDTO lemma = new LemmaDTO();
                lemma.setLemma_id(String.valueOf(rs.getInt("lemma_id")));
                lemma.setLemma_text(rs.getString("lemma_text"));
                lemma.setRoot_id(rs.getInt("root_id"));
                lemma.setUser_id(rs.getLong("user_id"));
                return lemma;
            });
        } catch (Exception e) {
            return null;
        }
    }

    @Override
    public List<LemmaDTO> getLemmasByRootId(int rootId, Long userId) {
        String query = "SELECT l.*, r.root_text FROM Lemma l " +
                       "JOIN Root r ON l.root_id = r.root_id " +
                       "WHERE l.root_id = ? AND l.user_id = ? " +
                       "ORDER BY l.lemma_text";
        
        return jdbcTemplate.query(query, new Object[]{rootId, userId}, (rs, rowNum) -> {
            LemmaDTO lemma = new LemmaDTO();
            lemma.setLemma_id(String.valueOf(rs.getInt("lemma_id")));
            lemma.setLemma_text(rs.getString("lemma_text"));
            lemma.setRoot_id(rs.getInt("root_id"));
            lemma.setUser_id(rs.getLong("user_id"));
            return lemma;
        });
    }

    @Override
    public List<LemmaContextDTO> getLemmasByUserId(Long userId) {

        String sql = """
            SELECT DISTINCT
                l.lemma_text,
                pt.name   AS poet_name,
                po.title  AS poem_title,
                b.title   AS book_title
            FROM Lemma l
            JOIN Token t ON t.lemma_id = l.lemma_id
            JOIN VerseTokens vt ON vt.token_id = t.token_id
            JOIN Verse v ON v.verse_id = vt.verse_id
            JOIN Poem po ON po.poem_id = v.poem_id
            JOIN Poet pt ON pt.poet_id = po.poet_id
            LEFT JOIN Book b ON b.book_id = po.book_id
            WHERE l.user_id = ?
            ORDER BY l.lemma_text
        """;

        return jdbcTemplate.query(sql, new Object[]{userId}, (rs, rowNum) -> {
            LemmaContextDTO dto = new LemmaContextDTO();
            dto.setLemmaText(rs.getString("lemma_text"));
            dto.setPoetName(rs.getString("poet_name"));
            dto.setPoemTitle(rs.getString("poem_title"));
            dto.setBookTitle(rs.getString("book_title")); // may be null
            return dto;
        });
    }

}
