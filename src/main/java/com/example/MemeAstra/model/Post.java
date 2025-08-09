package com.example.MemeAstra.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "post")
public class Post {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String text;

    @Column(nullable = false)
    private String caption;

    @Column(nullable = false)
    private String genre;

    @Column(name = "created_at", updatable = false, nullable = false)
    private LocalDateTime createdAt;

    @Column(name = "posted_by", updatable = false, nullable = false)
    private String postedBy;

    @Column(nullable = false)
    private int likes;

    @Column(nullable = false)
    private int views;

    @Lob // Indicates that this field should be treated as a large object
    @Column(name = "media", columnDefinition="LONGBLOB")
    private byte[] media; // Store the media as a byte array

    @Column(name = "media_type")
    private String mediaType; // Store the media type

    // Constructors, getters, and setters

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.likes = 0;
    }

    public Post() {
    }

    public Post(String text, String caption, String genre, String postedBy) {
        this.text = text;
        this.caption = caption;
        this.genre = genre;
        this.postedBy = postedBy;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCaption() {
        return caption;
    }

    public void setCaption(String caption) {
        this.caption = caption;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public String getPostedBy() {
        return postedBy;
    }

    public void setPostedBy(String postedBy) {
        this.postedBy = postedBy;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public int getLikes() {
        return likes;
    }

    public int getViews() {
        return views;
    }

    public void setLikes(int likes) {
        this.likes = likes;
    }

    public void setViews(int views) {
        this.views = views;
    }

    public byte[] getMedia() {
        return media;
    }

    public void setMedia(byte[] media) {
        this.media = media;
    }

    public String getMediaType() {
        return mediaType;
    }

    public void setMediaType(String mediaType) {
        this.mediaType = mediaType;
    }

    public void incrementViews() {
        this.views++;
    }

    @Override
    public String toString() {
        return "Post{" +
                "id=" + id +
                ", text='" + text + '\'' +
                ", caption='" + caption + '\'' +
                ", genre='" + genre + '\'' +
                ", createdAt=" + createdAt +
                ", postedBy='" + postedBy + '\'' +
                '}';
    }
}
