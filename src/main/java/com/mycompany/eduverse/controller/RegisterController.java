package com.mycompany.eduverse.controller;

import com.mycompany.eduverse.auth.AuthService;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.util.regex.Pattern;

public class RegisterController {
    @FXML private TextField nameField;
    @FXML private TextField emailField;
    @FXML private PasswordField passwordField;
    @FXML private PasswordField confirmPasswordField;
    @FXML private ComboBox<String> roleComboBox;
    @FXML private Label statusLabel;

    private final AuthService authService = new AuthService();

    // Requires: something@something.extension (extension = 2+ letters)
    private static final Pattern EMAIL_PATTERN = Pattern.compile(
            "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
    );

    @FXML
    private void initialize() {
        roleComboBox.getItems().addAll("STUDENT", "INSTRUCTOR");
    }

    @FXML
    private void handleRegister(ActionEvent event) throws Exception {
        String name = nameField.getText().trim();
        String email = emailField.getText().trim();
        String password = passwordField.getText();
        String confirmPassword = confirmPasswordField.getText();
        String role = roleComboBox.getValue();

        if (name.isEmpty() || email.isEmpty() || password.isEmpty()) {
            statusLabel.setText("Please fill in all fields.");
            return;
        }
        if (!EMAIL_PATTERN.matcher(email).matches()) {
            statusLabel.setText("Please enter a valid email address (e.g. name@example.com).");
            return;
        }
        if (role == null) {
            statusLabel.setText("Please select a role.");
            return;
        }
        if (!password.equals(confirmPassword)) {
            statusLabel.setText("Passwords do not match.");
            return;
        }
        if (password.length() < 4) {
            statusLabel.setText("Password must be at least 4 characters.");
            return;
        }

        boolean success = authService.register(name, email, password, role);
        if (!success) {
            statusLabel.setText("An account with this email already exists.");
            return;
        }
        new com.mycompany.eduverse.storage.LogManager().log("REGISTER", email, "New " + role + " account created");

        goToLogin(event);
    }

    @FXML
    private void goToLogin(ActionEvent event) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/mycompany/eduverse/view/login.fxml"));
        Parent root = loader.load();
        Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.setTitle("EduVerse");
    }
}