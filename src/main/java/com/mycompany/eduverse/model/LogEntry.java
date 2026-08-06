package com.mycompany.eduverse.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class LogEntry {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private final String timestamp;
    private final String action;
    private final String actor;
    private final String details;

    public LogEntry(String action, String actor, String details) {
        this.timestamp = LocalDateTime.now().format(FORMATTER);
        this.action = action;
        this.actor = actor;
        this.details = details;
    }

    public LogEntry(String timestamp, String action, String actor, String details) {
        this.timestamp = timestamp;
        this.action = action;
        this.actor = actor;
        this.details = details;
    }

    public String getTimestamp() { return timestamp; }
    public String getAction() { return action; }
    public String getActor() { return actor; }
    public String getDetails() { return details; }
}