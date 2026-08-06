package com.mycompany.eduverse.model;

public abstract class LearningMaterial {
    private String materialId;
    private String title;
    private String description;

    public LearningMaterial(String materialId, String title, String description) {
        this.materialId = materialId;
        this.title = title;
        this.description = description;
    }

    public String getMaterialId() {
        return materialId;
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

    // Every subclass must define how it displays its own info
    public abstract void displayInfo();

    @Override
    public String toString() {
        return getTitle();
    }
}
