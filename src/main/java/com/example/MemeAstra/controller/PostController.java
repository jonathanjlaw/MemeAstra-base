package com.example.MemeAstra.controller;

import com.example.MemeAstra.model.Post;
import com.example.MemeAstra.service.LikeService;
import com.example.MemeAstra.service.PostService;

import jakarta.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Map;

@Controller
public class PostController {

    @Autowired
    private PostService postService;

    @Autowired
    private LikeService likeService;

    // You'll need to inject the HttpServletRequest for this to work
    @Autowired
    private HttpServletRequest request;

    @PostMapping("/posts/upload")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> uploadPost(
            @RequestParam("text") String text,
            @RequestParam("caption") String caption,
            @RequestParam("handle") String handle,
            @RequestParam("genre") String genre,
            @RequestParam("media") MultipartFile media) {
        try {
            Post post = postService.createPost(text, caption, handle, genre, media);
            return ResponseEntity.ok(Map.of(
                "success", true,
                "post", post
            ));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of(
                "success", false,
                "message", e.getMessage()
            ));
        }
    }

    @GetMapping("/posts/image/{id}")
    @ResponseBody
    public ResponseEntity<byte[]> getImage(@PathVariable Long id) {
        Post post = postService.getPostById(id);
        if (post != null && post.getMedia() != null) {
            HttpHeaders headers = new HttpHeaders(); // create header for response
            headers.setContentType(MediaType.parseMediaType(post.getMediaType())); // // Set the content type based on
                                                                                   // media type
            headers.setContentLength(post.getMedia().length); // Ensure this header is set for correct content length
            return new ResponseEntity<>(post.getMedia(), headers, HttpStatus.OK); // Return the media as a
                                                                                  // ResponseEntity with HTTP status OK
        }
        // Return a 404 Not Found response if the post or media does not exist
        return ResponseEntity.notFound().build();
    }

    // Users can like the post
    @PostMapping("/posts/like")
    public String likePost(@RequestParam("postId") Long postId,
            @RequestParam("email") String email,
            RedirectAttributes redirectAttributes) {
        likeService.addLike(postId, email);
        Post post = postService.getPostById(postId);
        if (post != null) {
            redirectAttributes.addAttribute("id", postId); // This will be used to construct the redirect URL
            // Add the referrer URL if it exists
            String referrer = request.getHeader("Referer");
            if (referrer != null) {
                redirectAttributes.addFlashAttribute("referrer", referrer);
            }
            return "redirect:/posts/view/{id}";
        }
        // If the post is not found, you might want to redirect to a default page or
        // show an error
        return "redirect:/home";
    }

    @PostMapping("/incrementView")
    public ResponseEntity<String> incrementView(@RequestParam Long postId) {
        postService.incrementViews(postId);
        return ResponseEntity.ok("View incremented");
    }

    // Displays all the posts (in the "post" table) from the database, to the
    // frontend timeline
    @GetMapping("/timeline")
    public ModelAndView getTimelinePosts() {
        List<Post> posts = postService.getAllPosts();
        ModelAndView mav = new ModelAndView("timeline");
        mav.addObject("posts", posts);
        return mav;
    }

    // Display the edit post form
    @GetMapping("/posts/edit/{id}")
    public ModelAndView editPostForm(@PathVariable Long id) {
        Post post = postService.getPostById(id);
        ModelAndView mav = new ModelAndView("edit_post"); // Create a view for editing the post
        mav.addObject("post", post);
        return mav;
    }

    // Update the post
    @PostMapping("/posts/edit/{id}")
    public ModelAndView updatePost(@PathVariable Long id, @RequestParam("text") String text, @RequestParam("caption") String caption) {
        Post existingPost = postService.getPostById(id);
        if (existingPost != null) {
            existingPost.setText(text);
            existingPost.setCaption(caption);
            postService.updatePost(existingPost);
        }
        return new ModelAndView("redirect:/home"); // Redirect to the timeline after updating
    }

    // Delete the post
    @GetMapping("/posts/delete/{id}")
    public ModelAndView deletePost(@PathVariable Long id) {
        postService.deletePostAndLikes(id);
        return new ModelAndView("redirect:/home"); // Redirect to the timeline after deletion
    }

    @GetMapping("/advanced-studio")
    public String advancedStudio() {
        // Returns the name of the Thymeleaf template to be rendered
        return "AdvancedStudio"; // Corresponds to src/main/resources/templates/advancedStudio.html
    }

    @GetMapping("/posts/genre/{genre}")
    public ModelAndView getPostsByGenre(@PathVariable(required = false) String genre) {
        List<Post> posts;
        if (genre == null || genre.equalsIgnoreCase("None")) {
            posts = postService.getAllPosts(); // Fetch all posts if genre is None or null
        } else {
            posts = postService.getPostsByGenre(genre);
        }
        ModelAndView mav = new ModelAndView("homepage");
        mav.addObject("posts", posts);
        mav.addObject("selectedGenre", genre != null && !genre.equalsIgnoreCase("None") ? genre : "All"); // For UI
                                                                                                          // feedback
        return mav;
    }

    @GetMapping("/posts/view/{id}")
    public ModelAndView viewPost(@PathVariable Long id) {
        Post post = postService.getPostById(id);

        ModelAndView mav = new ModelAndView("post"); // Create or use the Thymeleaf template for viewing a post
        mav.addObject("post", post);
        return mav;
    }

}
