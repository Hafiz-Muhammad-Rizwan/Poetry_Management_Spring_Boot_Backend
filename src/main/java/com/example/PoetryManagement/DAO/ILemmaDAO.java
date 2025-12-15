package com.example.PoetryManagement.DAO;

import java.util.List;

import com.example.PoetryManagement.DTO.LemmaContextDTO;
import com.example.PoetryManagement.DTO.LemmaDTO;

public interface ILemmaDAO {
    
    /**
     * Add a new lemma to the database
     * @param lemma The lemma to add
     * @return true if successful, false otherwise
     */
    boolean addLemma(LemmaDTO lemma);
    
    /**
     * Get a lemma by its ID
     * @param lemmaId The lemma ID
     * @return LemmaDTO if found, null otherwise
     */
    LemmaDTO getLemmaById(int lemmaId);
    
    /**
     * Get a lemma by its text and root ID
     * @param lemmaText The lemma text to search for
     * @param rootId The root ID this lemma belongs to
     * @param userId The user ID who owns the lemma
     * @return LemmaDTO if found, null otherwise
     */
    LemmaDTO getLemmaByTextAndRoot(String lemmaText, int rootId, Long userId);
    
    /**
     * Get all lemmas for a specific root
     * @param rootId The root ID
     * @param userId The user ID
     * @return List of lemmas for the root
     */
    List<LemmaDTO> getLemmasByRootId(int rootId, Long userId);
    
    /**
     * Get all lemmas for a specific user
     * @param userId The user ID
     * @return List of all lemmas belonging to the user
     */
    List<LemmaContextDTO> getLemmasByUserId(Long userId);
}
