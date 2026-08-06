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

public class StudentDashboardController {
    @FXML private Label userBadge;
    @FXML private Label enrolledCount;
    @FXML private Label completedCount;
    @FXML private Label avgProgress;
    @FXML private Label avgQuizScore;
    @FXML private TableView<?> coursesTable;

    private User currentUser;

    public void setUser(User user) {
        this.currentUser = user;
        userBadge.setText(user.getName() + " (Student)");
        // TODO: load real enrollment stats via a CourseService later
        enrolledCount.setText("0");
        completedCount.setText("0");
        avgProgress.setText("0%");
        avgQuizScore.setText("0%");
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