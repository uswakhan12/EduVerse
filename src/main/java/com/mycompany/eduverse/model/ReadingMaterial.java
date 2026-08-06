package com.mycompany.eduverse.model;

public class ReadingMaterial extends LearningMaterial {
    private String filePath;
    private int pageCount;

    public ReadingMaterial(String materialId, String title, String description,
                           String filePath, int pageCount) {
        super(materialId, title, description);
        this.filePath = filePath;
        this.pageCount = pageCount;
    }

    public String getFilePath() {
        return filePath;
    }

    public int getPageCount() {
        return pageCount;
    }

    @Override
    public void displayInfo() {
        System.out.println("[Reading Material] " + getTitle() + " (" + pageCount + " pages)");
        System.out.println("Description: " + getDescription());
    }
}
