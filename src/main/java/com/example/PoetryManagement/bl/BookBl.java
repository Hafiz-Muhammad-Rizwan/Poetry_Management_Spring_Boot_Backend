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
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.PoetryManagement.DAO.IDataAccessFacad;
import com.example.PoetryManagement.DAO.UserTable;
import com.example.PoetryManagement.DTO.BookDTO;
@RestController
@CrossOrigin(origins = {
        "http://localhost:5173",
        "https://poetry-management-spring-boot.vercel.app"
})
@RequestMapping("/books")
public class BookBl {

    @Autowired
    private IDataAccessFacad dataAccessFacad;

    @PostMapping("/addBook")
    public ResponseEntity<?> addBook(@RequestBody BookDTO book,
                                     @AuthenticationPrincipal String username) {

        UserTable user = dataAccessFacad.findByUsername(username);
        book.setUserId(user.getId());

        boolean success = dataAccessFacad.addBook(book);

        if (success) {
            return ResponseEntity.ok("Book added successfully");
        } else {
            return ResponseEntity.status(500).body("Failed to add book");
        }
    }

    @PutMapping("/updateBook")
    public ResponseEntity<?> updateBook(@RequestBody BookDTO book,
                                        @AuthenticationPrincipal String username) {

        UserTable user = dataAccessFacad.findByUsername(username);
        book.setUserId(user.getId());   // 🔥 Important fix

        boolean success = dataAccessFacad.updateBook(book);

        if (success) {
            return ResponseEntity.ok("Book updated successfully");
        } else {
            return ResponseEntity.status(404).body("Book not found or update failed");
        }
    }

    @DeleteMapping("/deleteBook/{id}")
    public ResponseEntity<?> deleteBook(@PathVariable int id,
                                        @AuthenticationPrincipal String username) {

        UserTable user = dataAccessFacad.findByUsername(username);

        boolean success = dataAccessFacad.deleteBook(id, user.getId());

        if (success) {
            return ResponseEntity.ok("Book deleted successfully");
        } else {
            return ResponseEntity.status(404).body("Book not found");
        }
    }

    @GetMapping("/getBooks")
    public ResponseEntity<List<BookDTO>> getBooks(@AuthenticationPrincipal String username) {

        UserTable user = dataAccessFacad.findByUsername(username);

        return ResponseEntity.ok(dataAccessFacad.getBooks(user.getId()));
    }
}
