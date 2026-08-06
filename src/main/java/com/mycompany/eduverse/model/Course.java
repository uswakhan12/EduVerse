package com.mycompany.eduverse.model;

import java.util.ArrayList;

public class Course {
    private String courseId;
    private String title;
    private String description;
    private int capacity;
    private Subject subject;
    private String instructorId;
    private String status; // "Draft" or "Published"
    private ArrayList<LearningMaterial> materials;
    private ArrayList<String> enrolledStudentIds;

    public Course(String courseId, String title, String description,
                  int capacity, Subject subject, String instructorId) {
        this.courseId = courseId;
        this.title = title;
        this.description = description;
        this.capacity = capacity;
        this.subject = subject;
        this.instructorId = instructorId;
        this.status = "Draft";
        this.materials = new ArrayList<>();
        this.enrolledStudentIds = new ArrayList<>();
    }

    public String getCourseId() {
        return courseId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getCapacity() {
        return capacity;
    }

    public Subject getSubject() {
        return subject;
    }

    public String getInstructorId() {
        return instructorId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public ArrayList<LearningMaterial> getMaterials() {
        return materials;
    }

    public void addMaterial(LearningMaterial material) {
        materials.add(material);
    }

    public void removeMaterial(String materialId) {
        materials.removeIf(m -> m.getMaterialId().equals(materialId));
    }

    // Used directly by the TableView column for "Content Items"
    public int getContentCount() {
        return materials.size();
    }

    public ArrayList<String> getEnrolledStudentIds() {
        return enrolledStudentIds;
    }

    // Used directly by the TableView column for "Students"
    public int getStudentsEnrolled() {
        return enrolledStudentIds.size();
    }

    @Override
    public String toString() {
        return title;
    }
}