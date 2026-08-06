package com.mycompany.eduverse.model;

public class Student extends User {
    public Student(String userId, String name, String email, String passwordHash) {
        super(userId, name, email, passwordHash);
    }
    public Student(String userId, String name, String email, String passwordHash, String status) {
        super(userId, name, email, passwordHash, status);
    }
    @Override
    public String getRole() { return "STUDENT"; }
}