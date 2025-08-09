package com.example.MemeAstra.repo;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import com.example.MemeAstra.model.Post;

public interface PostRepository extends JpaRepository<Post, Long> {
    
    @Query("SELECT p FROM Post p ORDER BY p.likes DESC")
    Page<Post> findTopPostsByLikes(Pageable pageable);

    // New method to find top posts by creation date
    @Query("SELECT p FROM Post p ORDER BY p.createdAt DESC")
    Page<Post> findTopPostsByCreatedAt(Pageable pageable);

    // New method to find posts by genre
    List<Post> findByGenre(String genre);
}
