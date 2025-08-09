package com.example.MemeAstra.model;


import jakarta.persistence.*;

import java.util.Collection;
@Entity
@Table(uniqueConstraints = {
    @UniqueConstraint(columnNames = "email"),
    @UniqueConstraint(columnNames = "handle")
})
public class User {

   @Id
   @GeneratedValue(strategy = GenerationType.AUTO)
   private Long id;

   private String firstName;
   private String lastName;
   private String handle;
   private String email;
   private String password;
   private boolean isPremium;

   @ManyToMany(fetch = FetchType.EAGER, cascade = CascadeType.ALL)
   @JoinTable(
           name = "users_roles",
           joinColumns = @JoinColumn(
                   name = "user_id", referencedColumnName = "id"),
           inverseJoinColumns = @JoinColumn(
                   name = "role_id", referencedColumnName = "id"))
   private Collection<Role> roles;

   public User() {
   }

   public User(String firstName, String lastName, String email, String password, String handle) {
       this.firstName = firstName;
       this.lastName = lastName;
       this.email = email;
       this.password = password;
       this.handle = handle;
   }

   public User(String firstName, String lastName, String email, String password, Collection<Role> roles) {
       this.firstName = firstName;
       this.lastName = lastName;
       this.email = email;
       this.password = password;
       this.roles = roles;
   }

   public boolean isPremium() {
    return isPremium;
   }

   public void setPremium(boolean isPremium) {
    this.isPremium = isPremium;
   }
   
   public Long getId() {
       return id;
   }

   public void setId(Long id) {
       this.id = id;
   }

   public String getFirstName() {
       return firstName;
   }

   public void setFirstName(String firstName) {
       this.firstName = firstName;
   }

   public String getLastName() {
       return lastName;
   }

   public void setLastName(String lastName) {
       this.lastName = lastName;
   }

   public String getEmail() {
       return email;
   }

   public void setEmail(String email) {
       this.email = email;
   }

   public String getHandle() {
    return handle;
}

public void setHandle(String handle) {
    this.handle = handle;
}

   public String getPassword() {
       return password;
   }

   public void setPassword(String password) {
       this.password = password;
   }

   public Collection<Role> getRoles() {
       return roles;
   }

   public void setRoles(Collection<Role> roles) {
       this.roles = roles;
   }

   @Override
   public String toString() {
       return "User{" +
               "id=" + id +
               ", firstName='" + firstName + '\'' +
               ", lastName='" + lastName + '\'' +
               ", handle='" + handle + '\'' +
               ", email='" + email + '\'' +
               ", password='" + "*********" + '\'' +
               ", roles=" + roles +
               '}';
   }
}