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
import com.example.PoetryManagement.DTO.PoetDTO;
@RestController
@CrossOrigin(origins = {
        "http://localhost:5173",
        "https://poetry-management-spring-boot.vercel.app"
})
@RequestMapping("/poets")
public class PoetBl {

    @Autowired
    private IDataAccessFacad dataAccessFacad;

    @PostMapping("/addPoet")
    public ResponseEntity<?> addPoet(@RequestBody PoetDTO poet,
                                     @AuthenticationPrincipal String username) {

        UserTable user = dataAccessFacad.findByUsername(username);
        poet.setUserId(user.getId());

        boolean success = dataAccessFacad.addPoet(poet);

        if (success) {
            return ResponseEntity.ok("Poet added successfully");
        } else {
            return ResponseEntity.badRequest().body("Failed to add poet");
        }
    }

    @PutMapping("/updatePoet")
    public ResponseEntity<?> updatePoet(@RequestBody PoetDTO poet,
                                        @AuthenticationPrincipal String username) {

        UserTable user = dataAccessFacad.findByUsername(username);
        poet.setUserId(user.getId());

        boolean success = dataAccessFacad.updatePoet(poet);

        if (success) {
            return ResponseEntity.ok("Poet updated successfully");
        } else {
            return ResponseEntity.status(404).body("Poet not found or update failed");
        }
    }

    @DeleteMapping("/deletePoet/{id}")
    public ResponseEntity<?> deletePoet(@PathVariable int id,
                                        @AuthenticationPrincipal String username) {

        UserTable user = dataAccessFacad.findByUsername(username);

        boolean success = dataAccessFacad.deletePoet(id, user.getId());

        if (success) {
            return ResponseEntity.ok("Poet deleted successfully");
        } else {
            return ResponseEntity.status(404).body("Poet not found");
        }
    }

    @GetMapping("/getPoets")
    public ResponseEntity<List<PoetDTO>> getPoets(@AuthenticationPrincipal String username) {

        UserTable user = dataAccessFacad.findByUsername(username);

        return ResponseEntity.ok(dataAccessFacad.getPoets(user.getId()));
    }
}
