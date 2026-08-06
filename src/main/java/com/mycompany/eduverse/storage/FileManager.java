package com.mycompany.eduverse.storage;

import com.mycompany.eduverse.model.*;
import java.io.*;
import java.util.*;

public class FileManager {
    private static final String USERS_FILE = "data/users.csv";

    public synchronized void saveUser(User user) {
        try {
            File dir = new File("data");
            if (!dir.exists()) dir.mkdirs();
            File file = new File(USERS_FILE);

            if (file.exists() && file.length() > 0) {
                try (RandomAccessFile raf = new RandomAccessFile(file, "rw")) {
                    long length = raf.length();
                    raf.seek(length - 1);
                    int lastByte = raf.read();
                    if (lastByte != '\n') {
                        raf.seek(length);
                        raf.write('\n');
                    }
                }
            }

            try (BufferedWriter bw = new BufferedWriter(new FileWriter(file, true))) {
                bw.write(String.join(",",
                        user.getUserId(), user.getName(), user.getEmail(),
                        user.getPasswordHash(), user.getRole(), user.getStatus()));
                bw.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error saving user: " + e.getMessage());
        }
    }

    public synchronized List<User> loadAllUsers() {
        List<User> users = new ArrayList<>();
        File file = new File(USERS_FILE);
        if (!file.exists()) return users;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.isBlank()) continue;
                String[] parts = line.split("[,\\t]");
                if (parts.length < 5) continue;

                String id = parts[0].trim();
                String name = parts[1].trim();
                String email = parts[2].trim();
                String passwordHash = parts[3].trim();
                String role = parts[4].trim().toUpperCase();
                String status = parts.length >= 6 ? parts[5].trim().toUpperCase() : "ACTIVE";

                switch (role) {
                    case "STUDENT" -> users.add(new Student(id, name, email, passwordHash, status));
                    case "INSTRUCTOR" -> users.add(new Instructor(id, name, email, passwordHash, status));
                    case "ADMIN" -> users.add(new Admin(id, name, email, passwordHash, status));
                }
            }
        } catch (IOException e) {
            System.err.println("Error loading users: " + e.getMessage());
        }
        return users;
    }

    public synchronized void rewriteAllUsers(List<User> users) {
        try {
            File dir = new File("data");
            if (!dir.exists()) dir.mkdirs();
            try (BufferedWriter bw = new BufferedWriter(new FileWriter(USERS_FILE, false))) {
                for (User u : users) {
                    bw.write(String.join(",",
                            u.getUserId(), u.getName(), u.getEmail(),
                            u.getPasswordHash(), u.getRole(), u.getStatus()));
                    bw.newLine();
                }
            }
        } catch (IOException e) {
            System.err.println("Error rewriting users: " + e.getMessage());
        }
    }
}