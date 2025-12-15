package com.example.PoetryManagement.bl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.PoetryManagement.DAO.IDataAccessFacad;
import com.example.PoetryManagement.DAO.UserTable;
import com.example.PoetryManagement.DTO.VerseDTO;

import java.util.Map;

@RestController
@CrossOrigin(origins = {
        "http://localhost:5173",
        "https://poetry-management-spring-boot.vercel.app"
})
@RequestMapping("/verses")
public class VerseBl {

    @Autowired
    private IDataAccessFacad dataAccessFacad;
    
    @Autowired
    private LinguisticService linguisticService;

    @PostMapping("/addVerse")
    public ResponseEntity<?> addVerse(@RequestBody VerseDTO verse, @AuthenticationPrincipal String username) {

        UserTable user = dataAccessFacad.findByUsername(username);
        verse.setUserId(user.getId());

        boolean success = dataAccessFacad.addVerse(verse);

        if (success) {
            // Automatically analyze the verse text and store linguistic data
            try {
                int verseId = verse.getVerseId(); // Now available after addVerse
                String verseText = verse.getVerseText();
                
                System.out.println("Starting linguistic analysis for verse ID: " + verseId);
                
                Map<String, Object> analysisResult = linguisticService.analyzeAndStoreVerse(
                    verseId, 
                    verseText, 
                    user.getId()
                );
                
                // Build response with analysis info
                Map<String, Object> response = new java.util.HashMap<>();
                response.put("message", "Verse added successfully");
                response.put("verseId", verseId);
                response.put("analysisPerformed", analysisResult.get("success"));
                
                if (Boolean.TRUE.equals(analysisResult.get("success"))) {
                    response.put("tokensProcessed", analysisResult.get("tokensProcessed"));
                    System.out.println("Verse analyzed: " + analysisResult.get("tokensProcessed") + " tokens processed");
                } else {
                    response.put("analysisError", analysisResult.get("error"));
                    System.err.println("Linguistic analysis failed: " + analysisResult.get("error"));
                }
                
                return ResponseEntity.ok(response);
                
            } catch (Exception e) {
                // If analysis fails, verse is still saved, just log the error
                System.err.println("Error during linguistic analysis: " + e.getMessage());
                e.printStackTrace();
                
                Map<String, Object> response = new java.util.HashMap<>();
                response.put("message", "Verse added successfully but linguistic analysis failed");
                response.put("verseId", verse.getVerseId());
                response.put("analysisError", e.getMessage());
                return ResponseEntity.ok(response);
            }
        } else {
            return ResponseEntity.badRequest().body("Failed to add verse");
        }
    }

    @PutMapping("/updateVerse")
    public ResponseEntity<?> updateVerse(@RequestBody VerseDTO verse, @AuthenticationPrincipal String username) {
        UserTable user = dataAccessFacad.findByUsername(username);
        verse.setUserId(user.getId());

        boolean success = dataAccessFacad.updateVerse(verse);

        if (success) {
            return ResponseEntity.ok("Verse updated successfully");
        } else {
            return ResponseEntity.status(404).body("Verse not found or update failed");
        }
    }

    @DeleteMapping("/deleteVerse/{verseId}")
    public ResponseEntity<?> deleteVerse(@PathVariable int verseId, @AuthenticationPrincipal String username) {
        UserTable user = dataAccessFacad.findByUsername(username);

        boolean success = dataAccessFacad.deleteVerse(verseId, user.getId());

        if (success) {
            return ResponseEntity.ok("Verse deleted successfully");
        } else {
            return ResponseEntity.status(404).body("Verse not found");
        }
    }

    @GetMapping("/getVerse/{poemId}")
    public ResponseEntity<List<VerseDTO>> getVerseByPoemId(@PathVariable int poemId,
                                                           @AuthenticationPrincipal String username) {
        UserTable user = dataAccessFacad.findByUsername(username);

        List<VerseDTO> verses = dataAccessFacad.getVersesByPoemId(poemId, user.getId());

        return ResponseEntity.ok(verses);
    }

    @GetMapping("/getVerses")
    public ResponseEntity<List<VerseDTO>> getVerses(@AuthenticationPrincipal String username) {

        UserTable user = dataAccessFacad.findByUsername(username);

        return ResponseEntity.ok(dataAccessFacad.getVerses(user.getId()));
    }
}