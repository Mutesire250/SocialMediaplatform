package com.socialmedia_platform.Repository;

import com.socialmedia_platform.Entity.Post;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface PostRepository extends JpaRepository<Post, Long> {
    List<Post> findByCreatedBy_Id(Long authorId);
    List<Post> findByCreatedAtBetween(LocalDateTime start, LocalDateTime end);
}
