/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.eduverse.auth;



import com.mycompany.eduverse.model.*;
import com.mycompany.eduverse.storage.FileManager;
import java.security.MessageDigest;
import java.util.List;
import java.util.UUID;

public class AuthService {
    private final FileManager fileManager = new FileManager();
    private List<User> cachedUsers;

    public AuthService() {
        cachedUsers = fileManager.loadAllUsers();
    }

    private String hashPassword(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(password.getBytes());
            StringBuilder sb = new StringBuilder();
            for (byte b : hash) sb.append(String.format("%02x", b));
            return sb.toString();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public synchronized boolean register(String name, String email, String password, String role) {
        for (User u : cachedUsers) {
            if (u.getEmail().equalsIgnoreCase(email)) return false; // already exists
        }
        String id = UUID.randomUUID().toString();
        String hashed = hashPassword(password);

        User newUser = switch (role) {
            case "STUDENT" -> new Student(id, name, email, hashed);
            case "INSTRUCTOR" -> new Instructor(id, name, email, hashed);
            case "ADMIN" -> new Admin(id, name, email, hashed);
            default -> throw new IllegalArgumentException("Invalid role");
        };

        fileManager.saveUser(newUser);
        cachedUsers.add(newUser);
        return true;
    }

   public User login(String email, String password) {
    String hashed = hashPassword(password);
    for (User u : cachedUsers) {
        if (u.getEmail().equalsIgnoreCase(email) && u.getPasswordHash().equals(hashed)) {
            if (!u.isActive()) return null; // block suspended accounts
            return u;
        }
    }
    return null;
}

public boolean isSuspended(String email) {
    for (User u : cachedUsers) {
        if (u.getEmail().equalsIgnoreCase(email)) {
            return !u.isActive();
        }
    }
    return false;
}
}
