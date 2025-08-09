package com.example.MemeAstra.service;

import java.util.Arrays;
import java.util.Collection;
import java.util.stream.Collectors;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.MemeAstra.model.Role;
import com.example.MemeAstra.model.User;
import com.example.MemeAstra.repo.UsersignupDto;
import com.example.MemeAstra.repo.UserRepository;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepository userRepository, BCryptPasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void updatePassword(Long userId, String newPassword) {
        // Make sure to hash the password before saving
        User user = userRepository.findById(userId).orElseThrow();
        // Hash the new password here
        String hashedPassword = passwordEncoder.encode(newPassword);
        user.setPassword(hashedPassword);
        userRepository.save(user);
    }

    @Override
    public User findByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    @Override
    public User findByHandle(String handle) {
        return userRepository.findByHandle(handle);
    }

    @Override
    public User save(User user) { // Implementing the save method that accepts a User object
        user.setPassword(passwordEncoder.encode(user.getPassword())); // Ensure password is encoded
        user.setRoles(Arrays.asList(new Role("ROLE_USER"))); // Set default role
        return userRepository.save(user);
    }

    @Override
    public User save(UsersignupDto signup) { // Implementing the save method for UsersignupDto
        User user = new User();
        user.setFirstName(signup.getFirstName());
        user.setLastName(signup.getLastName());
        user.setEmail(signup.getEmail());
        user.setPassword(passwordEncoder.encode(signup.getPassword()));
        user.setHandle(signup.getHandle()); // Set the handle
        user.setRoles(Arrays.asList(new Role("ROLE_USER")));
        return userRepository.save(user);
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByEmail(username);

        // If user is not found by email, try to find by handle
        if (user == null) {
            user = userRepository.findByHandle(username);
        }

        if (user == null) {
            throw new UsernameNotFoundException("Invalid username or password.");
        }

        return new org.springframework.security.core.userdetails.User(user.getEmail(),
                user.getPassword(),
                mapRolesToAuthorities(user.getRoles()));
    }

    private Collection<? extends GrantedAuthority> mapRolesToAuthorities(Collection<Role> roles) {
        return roles.stream()
                .map(role -> new SimpleGrantedAuthority(role.getName()))
                .collect(Collectors.toList());
    }

    @Override
    public User getCurrentUser() {

        throw new UnsupportedOperationException("Unimplemented method 'getCurrentUser'");
    }
}
