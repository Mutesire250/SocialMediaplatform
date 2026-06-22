package com.socialmedia_platform.Controller;

import com.socialmedia_platform.Dto.CreatePostRequest;
import com.socialmedia_platform.Dto.PostResponse;
import com.socialmedia_platform.Entity.Post;
import com.socialmedia_platform.Service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/posts")

public class PostController {
    @Autowired
    private PostService postService;

    @PostMapping
    public PostResponse createPost(@RequestBody CreatePostRequest request) {
        return postService.createPost(request);
    }

    @GetMapping
    public List<Post> getAllPosts() {
        return postService.getAllPosts();
    }

    @GetMapping("/id")
    public Post getPostById(@RequestParam Long id) {
        return postService.getPostById(id);
    }

    @GetMapping("/author")
    public List<Post> getPostsByAuthor(@RequestParam Long authorId) {
        return postService.getPostsByAuthor(authorId);
    }

    @PutMapping
    public PostResponse updatePost(
            @RequestParam Long id,
            @RequestBody CreatePostRequest request) {
        return postService.updatePost(id, request);
    }

    @DeleteMapping
    public String deletePost(@RequestParam Long id) {
        return postService.deletePost(id);
    }
}
