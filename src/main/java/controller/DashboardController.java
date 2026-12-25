package controller;

import database.DatabaseConfig;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;

import java.io.IOException;
import java.net.URL;
import java.sql.*;
import java.util.ResourceBundle;

public class DashboardController implements Initializable {
    @FXML
    private StackPane contentArea;

    @FXML
    private Label missingMarksLabel;

    @FXML
    private Label openBatchesLabel;

    @FXML
    private Button refreshButton;

    @FXML
    private Label totalBatchesLabel;

    @FXML
    private Label totalStudentsLabel;

    private void loadContent(String fxmlFile) throws IOException {
        Parent content = FXMLLoader.load(getClass().getResource("/view/" + fxmlFile));
        contentArea.getChildren().setAll(content);
    }
    @FXML
    void btnBatchManagementOnAction(ActionEvent event) {

    }

    @FXML
    void btnDashboardOnAction(ActionEvent event) {

    }

    @FXML
    void btnGradeManagementOnAction(ActionEvent event) {

    }

    @FXML
    void btnReportManagementOnAction(ActionEvent event) {

    }

    @FXML
    void btnStudentManagementOnAction(ActionEvent event) throws IOException {
        loadContent("StudentManagement.fxml");
    }

    @FXML
    void refreshDashboard(ActionEvent event) throws SQLException {
        Connection connection = DriverManager.getConnection(DatabaseConfig.getUrl(), DatabaseConfig.getUsername(), DatabaseConfig.getPassword());

        Statement statement = connection.createStatement();

        ResultSet resultSet = statement.executeQuery("SELECT COUNT(*) AS TOTAL_STUDENTS FROM student");

        if(resultSet.next()){
            totalStudentsLabel.setText(resultSet.getString(1));
        }

        resultSet = statement.executeQuery("SELECT COUNT(*) AS TOTAL_BATCHES FROM batch");

        if(resultSet.next()){
            totalBatchesLabel.setText(resultSet.getString(1));
        }

        resultSet = statement.executeQuery("SELECT COUNT(*) AS OPEN_FOR_ENROLLMENT FROM batch WHERE batch_status = 1");

        if(resultSet.next()){

            openBatchesLabel.setText(resultSet.getString(1));
        }

        resultSet = statement.executeQuery("SELECT COUNT(*) AS PENDING FROM student WHERE prf_marks in (-1,-2) AND dbms_marks in (-1,-2)");

        if(resultSet.next()){

            missingMarksLabel.setText(resultSet.getString(1));
        }
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        try {
            refreshDashboard(new ActionEvent());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
