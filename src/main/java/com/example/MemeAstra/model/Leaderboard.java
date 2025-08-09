package com.example.MemeAstra.model;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.*;

@Entity
@Table(name = "leaderboard")
public class Leaderboard {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "post_id", nullable = false)
    private Long postId;

    @Column(name = "post_title", nullable = false)
    private String postTitle;

    @Column(name = "user_id", nullable = false)
    private String userId;

    @Column(name = "likes_count", nullable = false)
    private int likesCount;

    // Constructors, getters, and setters

    public Leaderboard() {
    }

    public Leaderboard(Long postId, String postTitle, String userId, Integer likesCount) {
        this.postId = postId;
        this.postTitle = postTitle;
        this.userId = userId;
        this.likesCount = likesCount;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getPostId() {
        return postId;
    }

    public void setPostId(Long postId) {
        this.postId = postId;
    }

    @JsonProperty("postText") // This will be the key in the JSON response
    public String getPostTitle() {
        return postTitle;
    }

    public void setPostTitle(String postTitle) {
        this.postTitle = postTitle;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public int getLikesCount() {
        return likesCount;
    }

    public void setLikesCount(int likesCount) {
        this.likesCount = likesCount;
    }

    @Override
    public String toString() {
        return "Leaderboard{" +
                "id=" + id +
                ", postId=" + postId +
                ", postTitle='" + postTitle + '\'' +
                ", userId=" + userId +
                ", likesCount=" + likesCount +
                '}';
    }
}
