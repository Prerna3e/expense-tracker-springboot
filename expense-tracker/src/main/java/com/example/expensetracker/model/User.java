package com.example.expensetracker.model;

import jakarta.persistence.*;

@Entity
@Table(name = "users")   // not "user" (because H2 has 'user' as a reserved word)
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    private String password;

    // ---- Constructors ----
    public User() {
    }

    public User(String email, String password) {
        this.email = email;
        this.password = password;
    }

    // ---- Getters & Setters ----
    public Long getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
