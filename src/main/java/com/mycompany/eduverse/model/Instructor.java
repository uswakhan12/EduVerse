
package com.mycompany.eduverse.model;



public class Instructor extends User {
    public Instructor(String userId, String name, String email, String passwordHash) {
        super(userId, name, email, passwordHash);
    }
    @Override
    public String getRole() { return "INSTRUCTOR"; }
}
