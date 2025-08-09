package com.example.MemeAstra.service;

import com.example.MemeAstra.model.Post;
import java.util.List;
import java.util.Optional;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.stereotype.Service;

@Service
public interface PostService {
    List<Post> getAllPosts();

    Optional<Post> findById(Long id);

    void deleteById(Long id);

    void incrementLikes(Long postId);

    void incrementViews(Long postId);

    List<Post> getMostLikedPosts(int limit);

    List<Post> getMostRecentPosts(int limit);

    Post getPostById(Long id);

    Post updatePost(Post post);

    void deletePostAndLikes(Long id); // Corrected method signature

    void deletePostById(Long id);

    Post save(Post post);

    List<Post> getPostsByGenre(String genre);

    Post createPost(String text, String caption, String handle, String genre, MultipartFile media);
}
