package com.mycompany.eduverse.controller;

import com.mycompany.eduverse.model.Course;
import com.mycompany.eduverse.model.Subject;
import com.mycompany.eduverse.model.User;
import com.mycompany.eduverse.model.LearningMaterial;
import com.mycompany.eduverse.model.VideoLecture;
import com.mycompany.eduverse.model.ReadingMaterial;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class InstructorDashboardController {
    @FXML private Label userBadge;
    @FXML private Label totalCourses;
    @FXML private Label totalStudents;
    @FXML private Label totalContent;
    @FXML private Label avgRating;
    @FXML private TableView<Course> coursesTable;
    @FXML private TableColumn<Course, String> colTitle;
    @FXML private TableColumn<Course, Integer> colStudentsEnrolled;
    @FXML private TableColumn<Course, Integer> colContentCount;
    @FXML private TableColumn<Course, String> colStatus;
    @FXML private TableColumn<Course, Void> colAction;

    private User currentUser;
    private ObservableList<Course> courseList = FXCollections.observableArrayList();

    public void setUser(User user) {
        this.currentUser = user;
        userBadge.setText(user.getName() + " (Instructor)");

        setupTableColumns();
        refreshStats();

        coursesTable.setItems(courseList);
    }

    private void setupTableColumns() {
        colTitle.setCellValueFactory(new PropertyValueFactory<>("title"));
        colStudentsEnrolled.setCellValueFactory(new PropertyValueFactory<>("studentsEnrolled"));
        colContentCount.setCellValueFactory(new PropertyValueFactory<>("contentCount"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
    }

    private void refreshStats() {
        totalCourses.setText(String.valueOf(courseList.size()));

        int studentSum = 0;
        int contentSum = 0;
        for (Course c : courseList) {
            studentSum += c.getStudentsEnrolled();
            contentSum += c.getContentCount();
        }
        totalStudents.setText(String.valueOf(studentSum));
        totalContent.setText(String.valueOf(contentSum));
        avgRating.setText("0.0"); // Ratings aren't part of your module, leave as placeholder
    }

    @FXML
    private void handleNewCourse(ActionEvent event) {
        Dialog<Course> dialog = new Dialog<>();
        dialog.setTitle("Create New Course");
        dialog.setHeaderText("Enter course details");

        ButtonType createButtonType = new ButtonType("Create", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(createButtonType, ButtonType.CANCEL);

        TextField titleField = new TextField();
        titleField.setPromptText("Course Title");
        TextField descField = new TextField();
        descField.setPromptText("Description");
        TextField capacityField = new TextField();
        capacityField.setPromptText("Capacity");
        ComboBox<Subject> subjectBox = new ComboBox<>();
        subjectBox.getItems().addAll(Subject.values());
        subjectBox.setPromptText("Select Subject");

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20));
        grid.add(new Label("Title:"), 0, 0);
        grid.add(titleField, 1, 0);
        grid.add(new Label("Description:"), 0, 1);
        grid.add(descField, 1, 1);
        grid.add(new Label("Capacity:"), 0, 2);
        grid.add(capacityField, 1, 2);
        grid.add(new Label("Subject:"), 0, 3);
        grid.add(subjectBox, 1, 3);

        dialog.getDialogPane().setContent(grid);

        dialog.setResultConverter(buttonType -> {
            if (buttonType == createButtonType) {
                int capacity;
                try {
                    capacity = Integer.parseInt(capacityField.getText());
                } catch (NumberFormatException ex) {
                    capacity = 30;
                }
                String courseId = "C" + (courseList.size() + 1);
                Subject subject = subjectBox.getValue() != null ? subjectBox.getValue() : Subject.COMPUTER_SCIENCE;

                return new Course(courseId, titleField.getText(), descField.getText(),
                        capacity, subject, currentUser.getUserId());
            }
            return null;
        });

        dialog.showAndWait().ifPresent(newCourse -> {
            courseList.add(newCourse);
            refreshStats();
        });
    }

    @FXML
    private void handleUploadContent(ActionEvent event) {
        if (courseList.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("No Courses");
            alert.setHeaderText(null);
            alert.setContentText("You need to create a course first before uploading content.");
            alert.showAndWait();
            return;
        }

        Dialog<LearningMaterial> dialog = new Dialog<>();
        dialog.setTitle("Upload Content");
        dialog.setHeaderText("Add learning material to a course");

        ButtonType uploadButtonType = new ButtonType("Upload", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(uploadButtonType, ButtonType.CANCEL);

        ComboBox<Course> courseBox = new ComboBox<>();
        courseBox.getItems().addAll(courseList);
        courseBox.setPromptText("Select Course");

        ComboBox<String> typeBox = new ComboBox<>();
        typeBox.getItems().addAll("Video Lecture", "Reading Material");
        typeBox.setPromptText("Select Type");

        TextField titleField = new TextField();
        titleField.setPromptText("Material Title");
        TextField descField = new TextField();
        descField.setPromptText("Description");

        TextField durationField = new TextField();
        durationField.setPromptText("Duration (minutes)");
        TextField pagesField = new TextField();
        pagesField.setPromptText("Page Count");

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20));
        grid.add(new Label("Course:"), 0, 0);
        grid.add(courseBox, 1, 0);
        grid.add(new Label("Type:"), 0, 1);
        grid.add(typeBox, 1, 1);
        grid.add(new Label("Title:"), 0, 2);
        grid.add(titleField, 1, 2);
        grid.add(new Label("Description:"), 0, 3);
        grid.add(descField, 1, 3);
        grid.add(new Label("Duration (min):"), 0, 4);
        grid.add(durationField, 1, 4);
        grid.add(new Label("Pages:"), 0, 5);
        grid.add(pagesField, 1, 5);

        dialog.getDialogPane().setContent(grid);

        dialog.setResultConverter(buttonType -> {
            if (buttonType == uploadButtonType) {
                Course selectedCourse = courseBox.getValue();
                String type = typeBox.getValue();
                if (selectedCourse == null || type == null) {
                    return null;
                }

                String materialId = "M" + (selectedCourse.getMaterials().size() + 1) + "-" + selectedCourse.getCourseId();
                LearningMaterial material;

                if (type.equals("Video Lecture")) {
                    int duration;
                    try {
                        duration = Integer.parseInt(durationField.getText());
                    } catch (NumberFormatException ex) {
                        duration = 10;
                    }
                    material = new VideoLecture(materialId, titleField.getText(), descField.getText(),
                            "videos/placeholder.mp4", duration);
                } else {
                    int pages;
                    try {
                        pages = Integer.parseInt(pagesField.getText());
                    } catch (NumberFormatException ex) {
                        pages = 5;
                    }
                    material = new ReadingMaterial(materialId, titleField.getText(), descField.getText(),
                            "docs/placeholder.pdf", pages);
                }

                selectedCourse.addMaterial(material);
                return material;
            }
            return null;
        });

        dialog.showAndWait().ifPresent(newMaterial -> {
            coursesTable.refresh();
            refreshStats();
        });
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