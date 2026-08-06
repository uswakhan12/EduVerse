package com.mycompany.eduverse.controller;

import com.mycompany.eduverse.auth.AuthService;
import com.mycompany.eduverse.model.*;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class LoginController {
    @FXML private TextField emailField;
    @FXML private PasswordField passwordField;
    @FXML private Label statusLabel;

    private final AuthService authService = new AuthService();

    @FXML
    private void handleLogin(ActionEvent event) throws Exception {
        String email = emailField.getText();
        String password = passwordField.getText();

        User user = authService.login(email, password);
        if (user == null) {
            statusLabel.setText("Invalid email or password.");
            return;
        }

        String fxmlPath;
        if (user instanceof Admin) {
            fxmlPath = "/com/mycompany/eduverse/view/admin_dashboard.fxml";
        } else if (user instanceof Instructor) {
            fxmlPath = "/com/mycompany/eduverse/view/instructor_dashboard.fxml";
        } else {
            fxmlPath = "/com/mycompany/eduverse/view/student_dashboard.fxml";
        }

        FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
        Parent root = loader.load();

        // Pass the logged-in user into the dashboard controller
        Object controller = loader.getController();
        if (controller instanceof AdminDashboardController c) c.setUser(user);
        else if (controller instanceof InstructorDashboardController c) c.setUser(user);
        else if (controller instanceof StudentDashboardController c) c.setUser(user);

        Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.setTitle("EduVerse");
    }
@FXML
private void goToRegister(ActionEvent event) throws Exception {
    FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/mycompany/eduverse/view/register.fxml"));
    Parent root = loader.load();
    Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
    stage.setScene(new Scene(root));
    stage.setTitle("EduVerse - Register");
}
    }
