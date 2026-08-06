package com.mycompany.eduverse.model;

public class VideoLecture extends LearningMaterial implements Streamable {
    private String videoFilePath;
    private int durationInMinutes;
    private boolean isPlaying;

    public VideoLecture(String materialId, String title, String description,
                        String videoFilePath, int durationInMinutes) {
        super(materialId, title, description);
        this.videoFilePath = videoFilePath;
        this.durationInMinutes = durationInMinutes;
        this.isPlaying = false;
    }

    public String getVideoFilePath() {
        return videoFilePath;
    }

    public int getDurationInMinutes() {
        return durationInMinutes;
    }

    @Override
    public void play() {
        isPlaying = true;
        System.out.println("Playing video: " + getTitle());
    }

    @Override
    public void pause() {
        isPlaying = false;
        System.out.println("Paused video: " + getTitle());
    }

    @Override
    public void stop() {
        isPlaying = false;
        System.out.println("Stopped video: " + getTitle());
    }

    @Override
    public void displayInfo() {
        System.out.println("[Video Lecture] " + getTitle() + " (" + durationInMinutes + " min)");
        System.out.println("Description: " + getDescription());
    }
}
