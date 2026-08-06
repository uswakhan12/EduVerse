package com.mycompany.eduverse.controller;

import com.mycompany.eduverse.model.User;
import com.mycompany.eduverse.storage.FileManager;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.PieChart;
import javafx.scene.chart.XYChart;

import java.util.List;

public class AdminAnalyticsController {
    @FXML private BarChart<String, Number> roleBarChart;
    @FXML private PieChart statusPieChart;

    private final FileManager fileManager = new FileManager();

    @FXML
    private void initialize() {
        List<User> users = fileManager.loadAllUsers();

        long students = users.stream().filter(u -> u.getRole().equals("STUDENT")).count();
        long instructors = users.stream().filter(u -> u.getRole().equals("INSTRUCTOR")).count();
        long admins = users.stream().filter(u -> u.getRole().equals("ADMIN")).count();

        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.getData().add(new XYChart.Data<>("Students", students));
        series.getData().add(new XYChart.Data<>("Instructors", instructors));
        series.getData().add(new XYChart.Data<>("Admins", admins));

        roleBarChart.getData().add(series);

        long active = users.stream().filter(User::isActive).count();
        long suspended = users.size() - active;

        statusPieChart.setData(FXCollections.observableArrayList(
                new PieChart.Data("Active", active),
                new PieChart.Data("Suspended", suspended)
        ));
    }
}