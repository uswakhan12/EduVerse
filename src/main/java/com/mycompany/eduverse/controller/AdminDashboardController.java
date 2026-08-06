package com.mycompany.eduverse.controller;

import com.mycompany.eduverse.model.User;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

import java.io.IOException;

public class AdminDashboardController {
    @FXML private Label userBadge;
    @FXML private StackPane contentPane;
    @FXML private Button navOverview;
    @FXML private Button navUsers;
    @FXML private Button navAnalytics;
    @FXML private Button navLogs;

    private User currentUser;

    public void setUser(User user) {
        this.currentUser = user;
        userBadge.setText(user.getName() + " (Admin)");
        showOverview(null);
    }

    @FXML
    private void showOverview(ActionEvent event) {
        loadView("/com/mycompany/eduverse/view/admin_overview.fxml", navOverview);
    }

    @FXML
    private void showUsers(ActionEvent event) {
        loadView("/com/mycompany/eduverse/view/admin_users.fxml", navUsers);
    }

    @FXML
    private void showAnalytics(ActionEvent event) {
        loadView("/com/mycompany/eduverse/view/admin_analytics.fxml", navAnalytics);
    }

    @FXML
    private void showLogs(ActionEvent event) {
        loadView("/com/mycompany/eduverse/view/admin_logs.fxml", navLogs);
    }

    private void loadView(String fxmlPath, Button activeButton) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
            Parent view = loader.load();

            Object controller = loader.getController();
            if (controller instanceof AdminUsersController c) c.setCurrentAdmin(currentUser);

            contentPane.getChildren().setAll(view);
            setActiveNav(activeButton);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void setActiveNav(Button active) {
        for (Button b : new Button[]{navOverview, navUsers, navAnalytics, navLogs}) {
            b.getStyleClass().remove("nav-button-active");
        }
        if (active != null) active.getStyleClass().add("nav-button-active");
    }

    @FXML
    private void handleLogout(ActionEvent event) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/mycompany/eduverse/view/login.fxml"));
        Parent root = loader.load();
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.setTitle("EduVerse - Login");
    }
}