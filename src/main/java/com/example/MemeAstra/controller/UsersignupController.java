package com.example.MemeAstra.controller;

import java.util.HashMap;
import java.util.Map;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import com.example.MemeAstra.model.User;
import com.example.MemeAstra.repo.UsersignupDto;
import com.example.MemeAstra.service.UserService;

@Controller
@RequestMapping("/signup")
public class UsersignupController {

    @Autowired
    private UserService userService;

    @ModelAttribute("user")
    public UsersignupDto usersignupDto() {
        System.out.println("IN  UserRegController->UsersignupDto()");
        return new UsersignupDto();
    }

    @GetMapping
    public String showsignupForm(Model model) {
        System.out.println("IN  UserRegController->showsignupForm()");
        return "signup";
    }

    @PostMapping
    public String registerUserAccount(@ModelAttribute("user") @Valid UsersignupDto userDto, BindingResult result) {
        System.out.println("IN  POST MAPPING UserRegController->registerUserAccount()");
    
        // Check if email is already taken
        User existingEmailUser = userService.findByEmail(userDto.getEmail());
        if (existingEmailUser != null) {
            result.rejectValue("email", null, "There is already an account registered with that email");
        }
    
        // Check if handle is already taken
        User existingHandleUser = userService.findByHandle(userDto.getHandle());
        if (existingHandleUser != null) {
            result.rejectValue("handle", null, "This handle is already taken");
        }
    
        if (result.hasErrors()) {
            System.out.println("Validation errors:" + result.getAllErrors());
            return "signup";
        }
    
        userService.save(userDto);
    
        return "redirect:/login?success";
    }

    @PostMapping("/check-email")
    @ResponseBody
    public ResponseEntity<Map<String, Boolean>> checkEmailAvailability(@RequestBody Map<String, String> payload) {
        String email = payload.get("email");
        boolean available = userService.findByEmail(email) == null;
        Map<String, Boolean> response = new HashMap<>();
        response.put("available", available);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PostMapping("/check-handle")
    @ResponseBody
    public ResponseEntity<Map<String, Boolean>> checkHandleAvailability(@RequestBody Map<String, String> payload) {
        String handle = payload.get("handle");
        boolean available = userService.findByHandle(handle) == null;
        Map<String, Boolean> response = new HashMap<>();
        response.put("available", available);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PostMapping("/users/changePassword")
    @ResponseBody
    public ResponseEntity<?> changePassword(@RequestParam String currentPassword, 
                                            @RequestParam String newPassword, 
                                            @RequestParam String confirmPassword) {
        User user = userService.getCurrentUser(); // Assuming you have a method to get the current logged in user

        if (!user.getPassword().equals(currentPassword)) {
            return ResponseEntity.ok(Map.of("success", false, "message", "Current password is incorrect"));
        }

        if (!newPassword.equals(confirmPassword)) {
            return ResponseEntity.ok(Map.of("success", false, "message", "New password and confirm password do not match"));
        }

        // Assuming you have a method to update user's password securely
        userService.updatePassword(user.getId(), newPassword);

        return ResponseEntity.ok(Map.of("success", true, "message", "Password changed successfully"));
    }
}