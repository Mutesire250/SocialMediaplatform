package com.socialmedia_platform.Service;

import com.socialmedia_platform.Dto.AuthorResponse;
import com.socialmedia_platform.Dto.CreateAuthorRequest;
import com.socialmedia_platform.Entity.Author;
import com.socialmedia_platform.Repository.AuthorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service

public class AuthorService {
    @Autowired
    private AuthorRepository authorRepository;

    public AuthorResponse createAuthor(CreateAuthorRequest request) {
        Author author = new Author();
        author.setFullname(request.getFullName());
        author.setUsername(request.getUsername());
        author.setEmail(request.getEmail());
        authorRepository.save(author);

        AuthorResponse response = new AuthorResponse();
        response.setMessage("Author created successfully!");
        response.setFullName(author.getFullname());
        response.setUsername(author.getUsername());
        response.setEmail(author.getEmail());
        response.setCreatedAt(author.getCreatedAt());
        return response;
    }

    public Author getAuthorById(Long id) {
        return authorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Author not found"));
    }

    public Author getAuthorByUsername(String username) {
        return authorRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Author not found"));
    }

    public Author getAuthorByEmail(String email) {
        return authorRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Author not found"));
    }

    public List<Author> getAllAuthors() {
        return authorRepository.findAll();
    }

    public List<Author> getAuthorsByPeriod(LocalDateTime start, LocalDateTime end) {
        return authorRepository.findByCreatedAtBetween(start, end);
    }

    public AuthorResponse updateBio(Long id, String bio) {
        Author author = getAuthorById(id);
        author.setBio(bio);
        authorRepository.save(author);

        AuthorResponse response = new AuthorResponse();
        response.setMessage("Bio updated successfully!");
        response.setFullName(author.getFullname());
        response.setUsername(author.getUsername());
        response.setEmail(author.getEmail());
        response.setCreatedAt(author.getCreatedAt());
        return response;
    }

    public AuthorResponse updateProfile(Long id, CreateAuthorRequest request) {
        Author author = getAuthorById(id);
        author.setFullname(request.getFullName());
        author.setUsername(request.getUsername());
        author.setEmail(request.getEmail());
        authorRepository.save(author);

        AuthorResponse response = new AuthorResponse();
        response.setMessage("Profile updated successfully!");
        response.setFullName(author.getFullname());
        response.setUsername(author.getUsername());
        response.setEmail(author.getEmail());
        response.setCreatedAt(author.getCreatedAt());
        return response;
    }

    public String deleteAuthor(Long id) {
        authorRepository.deleteById(id);
        return "Author deleted successfully!";
    }
}

