package com.mycompany.eduverse.controller;

import com.mycompany.eduverse.model.User;
import com.mycompany.eduverse.storage.FileManager;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import javafx.stage.Stage;

import java.util.List;

public class AdminDashboardController {
    @FXML private Label userBadge;
    @FXML private Label totalUsers;
    @FXML private Label totalStudents;
    @FXML private Label totalInstructors;
    @FXML private Label totalCourses;
    @FXML private TableView<?> usersTable;

    private User currentUser;
    private final FileManager fileManager = new FileManager();

    public void setUser(User user) {
        this.currentUser = user;
        userBadge.setText(user.getName() + " (Admin)");
        loadStats();
    }

    private void loadStats() {
        List<User> allUsers = fileManager.loadAllUsers();
        long students = allUsers.stream().filter(u -> u.getRole().equals("STUDENT")).count();
        long instructors = allUsers.stream().filter(u -> u.getRole().equals("INSTRUCTOR")).count();

        totalUsers.setText(String.valueOf(allUsers.size()));
        totalStudents.setText(String.valueOf(students));
        totalInstructors.setText(String.valueOf(instructors));
        totalCourses.setText("0"); // wire up once Course model/storage exists
    }

    @FXML
    private void handleLogout(ActionEvent event) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/mycompany/eduverse/view/login.fxml"));
        Parent root = loader.load();
        Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.setTitle("EduVerse - Login");
    }
}