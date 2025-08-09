package com.example.MemeAstra.model;

import jakarta.persistence.*;

@Entity
@Table(name = "likes")
public class Like {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "post_id", nullable = false)
    private Post post;

    @Column(name = "user_email", nullable = false) // it's actually the handle, no email. this can be changed once schema is dropped
    private String userHandle; // Change this to userHandle

    // Constructors, getters, and setters

    public Like() {}

    public Like(Post post, String userHandle) { // Update constructor
        this.post = post;
        this.userHandle = userHandle;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Post getPost() {
        return post;
    }

    public void setPost(Post post) {
        this.post = post;
    }

    public String getUserHandle() {
        return userHandle;
    }

    public void setUserHandle(String userHandle) {
        this.userHandle = userHandle;
    }
}
