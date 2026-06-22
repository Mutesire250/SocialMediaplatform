package com.socialmedia_platform.Controller;

import com.socialmedia_platform.Dto.AuthorResponse;
import com.socialmedia_platform.Dto.CreateAuthorRequest;
import com.socialmedia_platform.Entity.Author;
import com.socialmedia_platform.Service.AuthorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/authors")
public class AuthorController {

        @Autowired
        private AuthorService authorService;

        @PostMapping
        public AuthorResponse createAuthor(@RequestBody CreateAuthorRequest request) {
            return authorService.createAuthor(request);
        }

        @GetMapping
        public List<Author> getAllAuthors() {
            return authorService.getAllAuthors();
        }

        @GetMapping("/id")
        public Author getAuthorById(@RequestParam Long id) {
            return authorService.getAuthorById(id);
        }

        @GetMapping("/username")
        public Author getAuthorByUsername(@RequestParam String username) {
            return authorService.getAuthorByUsername(username);
        }

        @GetMapping("/email")
        public Author getAuthorByEmail(@RequestParam String email) {
            return authorService.getAuthorByEmail(email);
        }

        @PutMapping("/bio")
        public AuthorResponse updateBio(
                @RequestParam Long id, String bio) {
            return authorService.updateBio(id, bio);
        }

        @PutMapping
        public AuthorResponse updateProfile(
                @RequestParam Long id, @RequestBody CreateAuthorRequest request) {
            return authorService.updateProfile(id, request);
        }

        @DeleteMapping
        public String deleteAuthor(@RequestParam Long id) {
            authorService.deleteAuthor(id);
            return "Author deleted successfully!";
        }
}
