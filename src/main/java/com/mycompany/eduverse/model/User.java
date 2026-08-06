package com.mycompany.eduverse.model;

import java.io.Serializable;

public abstract class User implements Serializable {
    private String userId;
    private String name;
    private String email;
    private String passwordHash;
    private String status; // ACTIVE or SUSPENDED

    public User(String userId, String name, String email, String passwordHash) {
        this(userId, name, email, passwordHash, "ACTIVE");
    }

    public User(String userId, String name, String email, String passwordHash, String status) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.passwordHash = passwordHash;
        this.status = (status == null || status.isBlank()) ? "ACTIVE" : status;
    }

    public String getUserId() { return userId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPasswordHash() { return passwordHash; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public boolean isActive() { return "ACTIVE".equalsIgnoreCase(status); }

    public abstract String getRole();
}