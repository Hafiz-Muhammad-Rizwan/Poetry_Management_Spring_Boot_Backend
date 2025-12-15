package com.example.PoetryManagement.DAO;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import com.example.PoetryManagement.DTO.RootContextDTO;
import com.example.PoetryManagement.DTO.RootDTO;

@Repository
public class RootDAO implements IRootDAO {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public boolean addRoot(RootDTO root) {
        String query = "INSERT INTO Root (root_text, user_id) VALUES (?, ?)";
        
        KeyHolder keyHolder = new GeneratedKeyHolder();
        int rows = jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(query, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, root.getRoot_text());
            ps.setLong(2, root.getUser_id());
            return ps;
        }, keyHolder);
        
        if (rows > 0 && keyHolder.getKey() != null) {
            root.setRoot_id(keyHolder.getKey().intValue());
            return true;
        }
        return false;
    }

    @Override
    public RootDTO getRootById(int rootId) {
        String query = "SELECT * FROM Root WHERE root_id = ?";
        
        try {
            return jdbcTemplate.queryForObject(query, new Object[]{rootId}, (rs, rowNum) -> {
                RootDTO root = new RootDTO();
                root.setRoot_id(rs.getInt("root_id"));
                root.setRoot_text(rs.getString("root_text"));
                root.setUser_id(rs.getLong("user_id"));
                return root;
            });
        } catch (Exception e) {
            return null;
        }
    }

    @Override
    public RootDTO getRootByText(String rootText, Long userId) {
        String query = "SELECT * FROM Root WHERE root_text = ? AND user_id = ?";
        
        try {
            return jdbcTemplate.queryForObject(query, new Object[]{rootText, userId}, (rs, rowNum) -> {
                RootDTO root = new RootDTO();
                root.setRoot_id(rs.getInt("root_id"));
                root.setRoot_text(rs.getString("root_text"));
                root.setUser_id(rs.getLong("user_id"));
                return root;
            });
        } catch (Exception e) {
            return null;
        }
    }

    @Override
    public List<RootContextDTO> getRootsByUserId(Long userId) {

        String sql = """
            SELECT DISTINCT
                r.root_text,
                pt.name  AS poet_name,
                po.title AS poem_title,
                b.title  AS book_title
            FROM Root r
            JOIN Lemma l ON l.root_id = r.root_id
            JOIN Token t ON t.lemma_id = l.lemma_id
            JOIN VerseTokens vt ON vt.token_id = t.token_id
            JOIN Verse v ON v.verse_id = vt.verse_id
            JOIN Poem po ON po.poem_id = v.poem_id
            JOIN Poet pt ON pt.poet_id = po.poet_id
            LEFT JOIN Book b ON b.book_id = po.book_id
            WHERE r.user_id = ?
            ORDER BY r.root_text
        """;

        return jdbcTemplate.query(sql, new Object[]{userId}, (rs, rowNum) -> {
            RootContextDTO dto = new RootContextDTO();
            dto.setRootText(rs.getString("root_text"));
            dto.setPoetName(rs.getString("poet_name"));
            dto.setPoemTitle(rs.getString("poem_title"));
            dto.setBookTitle(rs.getString("book_title")); // may be null
            return dto;
        });
    }

}
