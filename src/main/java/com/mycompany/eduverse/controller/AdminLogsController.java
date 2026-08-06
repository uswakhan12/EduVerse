package com.mycompany.eduverse.controller;

import com.mycompany.eduverse.model.LogEntry;
import com.mycompany.eduverse.storage.LogManager;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class AdminLogsController {
    @FXML private TableView<LogEntry> logsTable;
    @FXML private TableColumn<LogEntry, String> colTimestamp;
    @FXML private TableColumn<LogEntry, String> colAction;
    @FXML private TableColumn<LogEntry, String> colActor;
    @FXML private TableColumn<LogEntry, String> colDetails;

    private final LogManager logManager = new LogManager();

    @FXML
    private void initialize() {
        colTimestamp.setCellValueFactory(new PropertyValueFactory<>("timestamp"));
        colAction.setCellValueFactory(new PropertyValueFactory<>("action"));
        colActor.setCellValueFactory(new PropertyValueFactory<>("actor"));
        colDetails.setCellValueFactory(new PropertyValueFactory<>("details"));
        refresh();
    }

    @FXML
    public void refresh() {
        logsTable.setItems(FXCollections.observableArrayList(logManager.loadLogs()));
    }
}