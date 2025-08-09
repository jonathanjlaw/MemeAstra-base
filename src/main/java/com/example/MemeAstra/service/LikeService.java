package com.example.MemeAstra.service;

import com.example.MemeAstra.model.Leaderboard;
import com.example.MemeAstra.model.Like;
import com.example.MemeAstra.model.Post;
import com.example.MemeAstra.repo.LikeRepository;
import com.example.MemeAstra.repo.LeaderboardRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class LikeService {

    @Autowired
    private LikeRepository likeRepository;

    @Autowired
    private PostService postService;

    @Autowired
    private LeaderboardRepository leaderboardRepository;

    /**
     * Adds a like to a post by a user.
     * param postId The ID of the post to like.
     * param userHandle The handle of the user liking the post.
     */

     public void removeLikesByPostId(Long postId) {
        likeRepository.deleteByPostId(postId);
    }

    public void addLike(Long postId, String userHandle) {
        // Find the post by its ID, otherwise, throw an exception if the post is not found.
        Post post = postService.findById(postId)
                .orElseThrow(() -> new RuntimeException("Post with ID " + postId + " not found"));

        // Check if the user has already liked the post using userHandle
        Optional<Like> existingLike = likeRepository.findByPostIdAndUserHandle(postId, userHandle);

        if (existingLike.isEmpty()) {
            // Create a new like entry
            Like like = new Like(post, userHandle);
            likeRepository.save(like); // Save the like repo
            post.setLikes(post.getLikes() + 1); // Increment the likes count
            postService.save(post); // Save the updated post

            updateLeaderboard(post);
        } else {
            System.out.println("Like already exists for post ID: " + postId + " by user: " + userHandle);
        }
    }

    private void updateLeaderboard(Post post) {
        // Check if the post is already in the leaderboard
        String userHandle = post.getPostedBy();
        Optional<Leaderboard> existingEntry = leaderboardRepository.findByPostId(post.getId());
        if (existingEntry.isPresent()) {
            // Update existing entry
            Leaderboard leaderboardEntry = existingEntry.get();
            leaderboardEntry.setLikesCount(post.getLikes());
            leaderboardRepository.save(leaderboardEntry);
        } else {
            // Create a new leaderboard entry
            Leaderboard leaderboardEntry = new Leaderboard(post.getId(), post.getText(), userHandle, post.getLikes());
            leaderboardRepository.save(leaderboardEntry);
        }
    }

}
