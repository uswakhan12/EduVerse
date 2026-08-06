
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

            try (BufferedWriter bw = new BufferedWriter(new FileWriter(USERS_FILE, true))) {
                bw.write(String.join(",",
                        user.getUserId(), user.getName(), user.getEmail(),
                        user.getPasswordHash(), user.getRole()));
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
                String[] parts = line.split(",");
                if (parts.length < 5) continue;
                String id = parts[0], name = parts[1], email = parts[2],
                       passwordHash = parts[3], role = parts[4];

                switch (role) {
                    case "STUDENT" -> users.add(new Student(id, name, email, passwordHash));
                    case "INSTRUCTOR" -> users.add(new Instructor(id, name, email, passwordHash));
                    case "ADMIN" -> users.add(new Admin(id, name, email, passwordHash));
                }
            }
        } catch (IOException e) {
            System.err.println("Error loading users: " + e.getMessage());
        }
        return users;
    }
}