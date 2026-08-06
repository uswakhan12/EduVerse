package com.mycompany.eduverse.model;

import java.io.Serializable;

public abstract class User implements Serializable {
    private String userId;
    private String name;
    private String email;
    private String passwordHash;

    public User(String userId, String name, String email, String passwordHash) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.passwordHash = passwordHash;
    }

    public String getUserId() { return userId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPasswordHash() { return passwordHash; }

    public abstract String getRole();
}