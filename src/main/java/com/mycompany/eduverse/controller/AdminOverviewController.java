package com.mycompany.eduverse.controller;

import com.mycompany.eduverse.model.LogEntry;
import com.mycompany.eduverse.model.User;
import com.mycompany.eduverse.storage.FileManager;
import com.mycompany.eduverse.storage.LogManager;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;

import java.util.List;

public class AdminOverviewController {
    @FXML private Label totalUsers;
    @FXML private Label totalStudents;
    @FXML private Label totalInstructors;
    @FXML private Label suspendedCount;
    @FXML private ListView<String> recentActivityList;

    private final FileManager fileManager = new FileManager();
    private final LogManager logManager = new LogManager();

    @FXML
    private void initialize() {
        List<User> users = fileManager.loadAllUsers();

        long students = users.stream().filter(u -> u.getRole().equals("STUDENT")).count();
        long instructors = users.stream().filter(u -> u.getRole().equals("INSTRUCTOR")).count();
        long suspended = users.stream().filter(u -> !u.isActive()).count();

        totalUsers.setText(String.valueOf(users.size()));
        totalStudents.setText(String.valueOf(students));
        totalInstructors.setText(String.valueOf(instructors));
        suspendedCount.setText(String.valueOf(suspended));

        List<LogEntry> logs = logManager.loadLogs();
        var items = FXCollections.<String>observableArrayList();
        int limit = Math.min(logs.size(), 15);
        for (int i = 0; i < limit; i++) {
            LogEntry l = logs.get(i);
            items.add(l.getTimestamp() + "  —  " + l.getAction() + "  (" + l.getActor() + ")  " + l.getDetails());
        }
        recentActivityList.setItems(items);
    }
}