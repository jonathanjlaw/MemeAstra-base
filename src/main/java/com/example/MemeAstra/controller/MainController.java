package com.example.MemeAstra.controller;

import com.example.MemeAstra.model.Leaderboard;
import com.example.MemeAstra.model.Post;
import com.example.MemeAstra.model.User;
import com.example.MemeAstra.repo.PostRepository;
import com.example.MemeAstra.service.LeaderboardService;
import com.example.MemeAstra.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import jakarta.servlet.http.HttpSession;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
public class MainController {

    @Autowired
    private PostRepository postRepository;

    @Autowired
    private UserService userService;

    @Autowired
    private LeaderboardService leaderboardService;

    @GetMapping("/")
    public String root(HttpSession session) {
        System.out.println("IN MainController->root()");
        session.getAttributeNames();

        Collection<? extends GrantedAuthority> userRoles;
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (principal instanceof UserDetails) {
            userRoles = ((UserDetails) principal).getAuthorities();
            for (GrantedAuthority userRole : userRoles) {
                if (userRole.getAuthority().equals("ROLE_MODERATOR")) {
                    System.out.println("USER ROLE=" + userRole.getAuthority());
                    return "redirect:/admin";
                }
            }
        }

        System.out.println("USER ROLE Defaults to Regular USER");
        return "redirect:/home";
    }

    @GetMapping("/home")
    public String home(Model model) {
        System.out.println("IN MainController->home()");

        // Fetch all posts
        List<Post> posts = postRepository.findAll();
        model.addAttribute("posts", posts);

        // Fetch top 10 posts for the leaderboard
        List<Leaderboard> topPosts = leaderboardService.getTop10Posts();
        System.out.println("Top Posts Size in Controller: " + topPosts.size()); // Log size
        model.addAttribute("topPosts", topPosts);
        System.out.println("Top Posts: " + topPosts); // Log the actual posts

        // Get user information
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication != null ? authentication.getName() : "Guest";

        User user = userService.findByEmail(email);
        String firstName = user != null ? user.getFirstName() : "Guest";
        String handle = user != null ? user.getHandle() : "UserHandle";

        model.addAttribute("firstName", firstName);
        model.addAttribute("email", email);
        model.addAttribute("handle", handle);

        return "homepage"; // Return the name of the view (homepage.html)
    }

    @GetMapping("/api/home")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> getHomeData() {
        List<Post> posts = postRepository.findAll();
        List<Leaderboard> topPosts = leaderboardService.getTop10Posts();

        Map<String, Object> response = new HashMap<>();
        response.put("posts", posts);
        response.put("topPosts", topPosts);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/admin")
    public String admin(Model model) {
        System.out.println("IN MainController->admin()");
        return "admin";
    }

    @GetMapping("/login")
    public String login(Model model) {
        System.out.println("IN MainController->login()");
        return "login";
    }

    @GetMapping("/user")
    public String userIndex() {
        System.out.println("IN MainController->userIndex()");
        return "user/index";
    }
}
