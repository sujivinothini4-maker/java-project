package com.example.model;

public class User {
    private int id;
    private String name;
    private String roll;
    private String email;
    private String passwordHash;
    private String role;

    public User() {}

    public User(String name, String roll, String email, String passwordHash) {
        this.name = name;
        this.roll = roll;
        this.email = email;
        this.passwordHash = passwordHash;
        this.role = "student";
    }

    // getters and setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getRoll() { return roll; }
    public void setRoll(String roll) { this.roll = roll; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPasswordHash() { return passwordHash; }
    public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
}
