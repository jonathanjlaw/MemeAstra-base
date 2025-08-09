package com.example.MemeAstra.repo;

import com.example.MemeAstra.model.Like;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface LikeRepository extends JpaRepository<Like, Long> {
    
    @Query("SELECT l.post.id, COUNT(l) FROM Like l GROUP BY l.post.id ORDER BY COUNT(l) DESC")
    List<Object[]> findTopLikedPosts(int limit);

    Optional<Like> findByPostIdAndUserHandle(Long postId, String userHandle);

    void deleteByPostId(Long postId);
}
