package com.mycompany.eduverse.controller;

import com.mycompany.eduverse.model.User;
import com.mycompany.eduverse.storage.FileManager;
import com.mycompany.eduverse.storage.LogManager;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;

import java.util.List;
import java.util.stream.Collectors;

public class AdminUsersController {
    @FXML private TableView<User> usersTable;
    @FXML private TableColumn<User, String> colName;
    @FXML private TableColumn<User, String> colEmail;
    @FXML private TableColumn<User, String> colRole;
    @FXML private TableColumn<User, String> colStatus;
    @FXML private TableColumn<User, Void> colActions;
    @FXML private TextField searchField;
    @FXML private ComboBox<String> roleFilter;

    private final FileManager fileManager = new FileManager();
    private final LogManager logManager = new LogManager();
    private User currentAdmin;
    private ObservableList<User> allUsers;

    public void setCurrentAdmin(User admin) {
        this.currentAdmin = admin;
    }

    @FXML
    private void initialize() {
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        colRole.setCellValueFactory(new PropertyValueFactory<>("role"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));

        roleFilter.getItems().addAll("All Roles", "STUDENT", "INSTRUCTOR", "ADMIN");
        roleFilter.setValue("All Roles");

        addActionButtons();
        loadUsers();

        searchField.textProperty().addListener((obs, oldVal, newVal) -> applyFilters());
        roleFilter.valueProperty().addListener((obs, oldVal, newVal) -> applyFilters());
    }

    private void loadUsers() {
        allUsers = FXCollections.observableArrayList(fileManager.loadAllUsers());
        usersTable.setItems(allUsers);
    }

    private void applyFilters() {
        String search = searchField.getText() == null ? "" : searchField.getText().toLowerCase().trim();
        String role = roleFilter.getValue();

        List<User> filtered = allUsers.stream()
                .filter(u -> search.isEmpty() || u.getName().toLowerCase().contains(search) || u.getEmail().toLowerCase().contains(search))
                .filter(u -> role == null || role.equals("All Roles") || u.getRole().equals(role))
                .collect(Collectors.toList());

        usersTable.setItems(FXCollections.observableArrayList(filtered));
    }

    private void addActionButtons() {
        colActions.setCellFactory(col -> new TableCell<>() {
            private final Button toggleBtn = new Button();
            private final Button deleteBtn = new Button("Delete");
            private final HBox box = new HBox(8, toggleBtn, deleteBtn);

            {
                toggleBtn.getStyleClass().add("secondary-button");
                deleteBtn.setStyle("-fx-background-color:#FEE2E2; -fx-text-fill:#DC2626; -fx-background-radius:8; -fx-cursor:hand; -fx-padding: 6 14 6 14;");

                toggleBtn.setOnAction(e -> toggleStatus(getTableView().getItems().get(getIndex())));
                deleteBtn.setOnAction(e -> confirmAndDelete(getTableView().getItems().get(getIndex())));
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    User u = getTableView().getItems().get(getIndex());
                    toggleBtn.setText(u.isActive() ? "Suspend" : "Activate");
                    setGraphic(box);
                }
            }
        });
    }

    private void toggleStatus(User u) {
        String newStatus = u.isActive() ? "SUSPENDED" : "ACTIVE";
        List<User> current = fileManager.loadAllUsers();
        for (User existing : current) {
            if (existing.getUserId().equals(u.getUserId())) existing.setStatus(newStatus);
        }
        fileManager.rewriteAllUsers(current);

        logManager.log(newStatus.equals("SUSPENDED") ? "SUSPEND_USER" : "ACTIVATE_USER",
                currentAdmin != null ? currentAdmin.getEmail() : "admin", "Target: " + u.getEmail());

        loadUsers();
        applyFilters();
    }

    private void confirmAndDelete(User u) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION,
                "Are you sure you want to delete " + u.getName() + "'s account? This cannot be undone.",
                ButtonType.YES, ButtonType.NO);
        alert.setHeaderText("Confirm Deletion");
        alert.showAndWait().ifPresent(response -> {
            if (response == ButtonType.YES) {
                List<User> current = fileManager.loadAllUsers();
                current.removeIf(existing -> existing.getUserId().equals(u.getUserId()));
                fileManager.rewriteAllUsers(current);

                logManager.log("DELETE_USER",
                        currentAdmin != null ? currentAdmin.getEmail() : "admin", "Deleted: " + u.getEmail());

                loadUsers();
                applyFilters();
            }
        });
    }
}