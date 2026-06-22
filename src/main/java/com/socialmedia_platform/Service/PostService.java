package com.socialmedia_platform.Service;

import com.socialmedia_platform.Dto.CreatePostRequest;
import com.socialmedia_platform.Dto.PostResponse;
import com.socialmedia_platform.Entity.Author;
import com.socialmedia_platform.Entity.Post;
import com.socialmedia_platform.Repository.PostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service

public class PostService {
    @Autowired
    private PostRepository postRepository;

    @Autowired
    private AuthorService authorService;

    public PostResponse createPost(CreatePostRequest request) {
        Author author = authorService.getAuthorById(request.getAuthorId());

        Post post = new Post();
        post.setTitle(request.getTitle());
        post.setContent(request.getContent());
        post.setCreatedBy(author);
        postRepository.save(post);

        return buildPostResponse("Post created successfully!", post);
    }

    public List<Post> getAllPosts() {
        return postRepository.findAll();
    }

    public Post getPostById(Long id) {
        return postRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Post not found"));
    }

    public List<Post> getPostsByAuthor(Long authorId) {
        return postRepository.findByCreatedBy_Id(authorId);
    }

    public List<Post> getPostsByPeriod(LocalDateTime start, LocalDateTime end) {
        return postRepository.findByCreatedAtBetween(start, end);
    }

    public PostResponse updatePost(Long id, CreatePostRequest request) {
        Post post = getPostById(id);
        post.setTitle(request.getTitle());
        post.setContent(request.getContent());
        postRepository.save(post);

        return buildPostResponse("Post updated successfully!", post);
    }

    public String deletePost(Long id) {
        postRepository.deleteById(id);
        return "Post deleted successfully!";
    }

    private PostResponse buildPostResponse(String message, Post post) {
        PostResponse response = new PostResponse();
        response.setMessage(message);
        response.setTitle(post.getTitle());
        response.setContent(post.getContent());
        response.setVisibility(post.getVisibility());
        response.setCreatedAt(post.getCreatedAt());
        response.setCreatedBy(post.getCreatedBy().getFullname());
        return response;
    }
}
