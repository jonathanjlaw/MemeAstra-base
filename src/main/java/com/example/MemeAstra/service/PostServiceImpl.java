package com.example.MemeAstra.service;

import com.example.MemeAstra.model.Post;
import com.example.MemeAstra.repo.LikeRepository;
import com.example.MemeAstra.repo.PostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

@Service
public class PostServiceImpl implements PostService {

    @Autowired
    private PostRepository postRepository;

    @Autowired
    private LikeRepository likeRepository;

    @Override
    public List<Post> getPostsByGenre(String genre) {
        return postRepository.findByGenre(genre);
    }

    @Override
    public Post save(Post post) {
        return postRepository.save(post);
    }

    @Override
    public List<Post> getAllPosts() {
        return postRepository.findAll(Sort.by(Sort.Direction.DESC, "createdAt"));
    }

    @Override
    public Optional<Post> findById(Long id) {
        return postRepository.findById(id);
    }

    @Override
    public void deleteById(Long id) {
        postRepository.deleteById(id);
    }

    @Override
    public Post getPostById(Long id) {
        return postRepository.findById(id).orElse(null);
    }

    @Override
    public Post updatePost(Post post) {
        return postRepository.save(post);
    }

    @Override
    @Transactional
    public void deletePostAndLikes(Long id) {
        likeRepository.deleteByPostId(id);
        postRepository.deleteById(id);
    }

    @Override
    public void incrementLikes(Long postId) {
        Optional<Post> postOpt = postRepository.findById(postId);
        if (postOpt.isPresent()) {
            Post post = postOpt.get();
            post.setLikes(post.getLikes() + 1);
            postRepository.save(post);
        }
    }

    @Override
    public void incrementViews(Long postId) {
        Optional<Post> postOpt = postRepository.findById(postId);
        postOpt.ifPresent(post -> {
            post.incrementViews();
            postRepository.save(post);  // This will update the views in the database
        });
    }

    @Override
    public List<Post> getMostLikedPosts(int limit) {
        PageRequest pageable = PageRequest.of(0, limit, Sort.by(Sort.Direction.DESC, "likes"));
        return postRepository.findTopPostsByLikes(pageable).getContent();
    }

    @Override
    public List<Post> getMostRecentPosts(int limit) {
        return postRepository.findAll(PageRequest.of(0, limit, Sort.by(Sort.Direction.DESC, "createdAt"))).getContent();
    }

    @Override
    public void deletePostById(Long id) {
        throw new UnsupportedOperationException("Unimplemented method 'deletePostById'");
    }

    @Override
    public Post createPost(String text, String caption, String handle, String genre, MultipartFile media) {
        Post post = new Post();
        post.setText(text);
        post.setCaption(caption);
        post.setPostedBy(handle);
        post.setGenre(genre);

        try {
            post.setMedia(media.getBytes());
            post.setMediaType(media.getContentType());
        } catch (IOException e) {
            throw new RuntimeException("Failed to store media file", e);
        }

        return postRepository.save(post);
    }
}