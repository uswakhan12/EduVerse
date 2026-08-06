package com.mycompany.eduverse.controller;

import com.mycompany.eduverse.model.User;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import javafx.stage.Stage;

public class InstructorDashboardController {
    @FXML private Label userBadge;
    @FXML private Label totalCourses;
    @FXML private Label totalStudents;
    @FXML private Label totalContent;
    @FXML private Label avgRating;
    @FXML private TableView<?> coursesTable;

    private User currentUser;

    public void setUser(User user) {
        this.currentUser = user;
        userBadge.setText(user.getName() + " (Instructor)");
        totalCourses.setText("0");
        totalStudents.setText("0");
        totalContent.setText("0");
        avgRating.setText("0.0");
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