package com.mycompany.eduverse;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class EduVerse extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        // Seed test user BEFORE the FXML/controller loads
        new com.mycompany.eduverse.auth.AuthService().register("Test User", "test@test.com", "1234", "STUDENT");

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/mycompany/eduverse/view/login.fxml"));
        Scene scene = new Scene(loader.load());
        stage.setTitle("EduVerse");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}