package com.example.PoetryManagement.bl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.PoetryManagement.DAO.IDataAccessFacad;
import com.example.PoetryManagement.DTO.LemmaDTO;
import com.example.PoetryManagement.DTO.RootDTO;
import com.example.PoetryManagement.DTO.TokenDTO;

/**
 * Service class for linguistic analysis of Arabic text.
 * Calls external NLP API and stores roots, lemmas, and tokens in database.
 */
@Service
public class LinguisticService {

    @Autowired
    private IDataAccessFacad dataAccessFacad;

    private final String NLP_API_URL = "https://innocenthafiz-nlp-arabic-pipeline.hf.space/analyze";

    /**
     * Analyzes Arabic verse text and stores linguistic data
     * 
     * @param verseId The verse ID to analyze
     * @param verseText The Arabic text to analyze
     * @param userId The user ID who owns the verse
     * @return Map with analysis results
     */
    public Map<String, Object> analyzeAndStoreVerse(int verseId, String verseText, Long userId) {
        Map<String, Object> result = new HashMap<>();
        
        try {
            if (verseText == null || verseText.trim().isEmpty()) {
                result.put("success", false);
                result.put("error", "Verse text is empty");
                return result;
            }

            // Step 1: Call external NLP API
            System.out.println("Calling NLP API for verse: " + verseId);
            Map<String, Object> apiResponse = callNLPApi(verseText);
            
            if (apiResponse == null || !apiResponse.containsKey("tokens")) {
                result.put("success", false);
                result.put("error", "NLP API returned no tokens");
                return result;
            }

            // Step 2: Process tokens from API response
            @SuppressWarnings("unchecked")
            List<Map<String, String>> tokens = (List<Map<String, String>>) apiResponse.get("tokens");
            
            if (tokens == null || tokens.isEmpty()) {
                result.put("success", true);
                result.put("tokensProcessed", 0);
                result.put("message", "No tokens found in verse");
                return result;
            }

            List<Map<String, Object>> processedTokens = new ArrayList<>();
            int successCount = 0;

            // Step 3: Process each token
            for (Map<String, String> tokenData : tokens) {
                try {
                    String rootText = tokenData.get("root");
                    String lemmaText = tokenData.get("lemma");
                    String tokenText = tokenData.get("token");
                    String segment = tokenData.get("segment");

                    // Skip if any required field is missing
                    if (rootText == null || lemmaText == null || tokenText == null) {
                        System.out.println("Skipping token with missing data");
                        continue;
                    }

                    // Process: Root -> Lemma -> Token -> Link to Verse
                    int tokenId = processToken(rootText, lemmaText, tokenText, segment, userId);
                    
                    if (tokenId > 0) {
                        // Link token to verse
                        dataAccessFacad.linkTokenToVerse(verseId, tokenId);
                        
                        // Add to result
                        Map<String, Object> tokenInfo = new HashMap<>();
                        tokenInfo.put("tokenId", tokenId);
                        tokenInfo.put("token", tokenText);
                        tokenInfo.put("lemma", lemmaText);
                        tokenInfo.put("root", rootText);
                        tokenInfo.put("segment", segment);
                        processedTokens.add(tokenInfo);
                        
                        successCount++;
                    }
                } catch (Exception e) {
                    System.err.println("Error processing individual token: " + e.getMessage());
                    // Continue with next token
                }
            }

            // Step 4: Build result
            result.put("success", true);
            result.put("verseId", verseId);
            result.put("tokensProcessed", successCount);
            result.put("totalTokens", tokens.size());
            result.put("tokens", processedTokens);
            
            System.out.println("Successfully processed " + successCount + " tokens for verse " + verseId);
            return result;

        } catch (Exception e) {
            System.err.println("Error in analyzeAndStoreVerse: " + e.getMessage());
            e.printStackTrace();
            result.put("success", false);
            result.put("error", "Analysis failed: " + e.getMessage());
            return result;
        }
    }

    /**
     * Processes a single token: creates Root, Lemma, Token and returns token ID
     */
    private int processToken(String rootText, String lemmaText, String tokenText, 
                            String segment, Long userId) {
        try {
            // Step 1: Get or create Root
            RootDTO root = dataAccessFacad.getRootByText(rootText, userId);
            if (root == null) {
                root = new RootDTO();
                root.setRoot_text(rootText);
                root.setUser_id(userId);
                boolean rootAdded = dataAccessFacad.addRoot(root);
                if (!rootAdded) {
                    System.err.println("Failed to add root: " + rootText);
                    return -1;
                }
                System.out.println("Created new root: " + rootText + " with ID: " + root.getRoot_id());
            }

            // Step 2: Get or create Lemma
            LemmaDTO lemma = dataAccessFacad.getLemmaByTextAndRoot(lemmaText, root.getRoot_id(), userId);
            if (lemma == null) {
                lemma = new LemmaDTO();
                lemma.setLemma_text(lemmaText);
                lemma.setRoot_id(root.getRoot_id());
                lemma.setUser_id(userId);
                boolean lemmaAdded = dataAccessFacad.addLemma(lemma);
                if (!lemmaAdded) {
                    System.err.println("Failed to add lemma: " + lemmaText);
                    return -1;
                }
                System.out.println("Created new lemma: " + lemmaText + " with ID: " + lemma.getLemma_id());
            }

            // Step 3: Get or create Token
            int lemmaId = Integer.parseInt(lemma.getLemma_id());
            TokenDTO token = dataAccessFacad.getTokenByTextAndLemma(tokenText, lemmaId, userId);
            if (token == null) {
                token = new TokenDTO();
                token.setTokenText(tokenText);
                token.setNormalizeToken(tokenText); // Can be enhanced with normalization
                token.setSegment(segment != null ? segment : tokenText);
                token.setLemmaId(lemmaId);
                token.setUserId(userId);
                boolean tokenAdded = dataAccessFacad.addToken(token);
                if (!tokenAdded) {
                    System.err.println("Failed to add token: " + tokenText);
                    return -1;
                }
                System.out.println("Created new token: " + tokenText + " with ID: " + token.getTokenId());
            }

            return token.getTokenId();

        } catch (Exception e) {
            System.err.println("Error processing token '" + tokenText + "': " + e.getMessage());
            return -1;
        }
    }

    /**
     * Calls the external NLP API to analyze Arabic text
     */
    @SuppressWarnings("unchecked")
    private Map<String, Object> callNLPApi(String text) {
        try {
            RestTemplate restTemplate = new RestTemplate();
            Map<String, String> apiRequest = new HashMap<>();
            apiRequest.put("text", text);

            System.out.println("Calling NLP API with text: " + text);
            Map<String, Object> response = restTemplate.postForObject(
                NLP_API_URL, 
                apiRequest, 
                Map.class
            );
            
            System.out.println("NLP API response received");
            return response;

        } catch (Exception e) {
            System.err.println("Error calling NLP API: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
}
