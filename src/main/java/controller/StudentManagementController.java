package controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class StudentManagementController {

    @FXML
    private Button btnAddStudent;

    @FXML
    private Button btnDeleteStudent;

    @FXML
    private Button btnUpdateStudent;

    @FXML
    private Button btnViewStudent;

    @FXML
    private TableColumn<?, ?> colBatch;

    @FXML
    private TableColumn<?, ?> colDateOfBirth;

    @FXML
    private TableColumn<?, ?> colEmail;

    @FXML
    private TableColumn<?, ?> colGender;

    @FXML
    private TableColumn<?, ?> colPhone;

    @FXML
    private TableColumn<?, ?> colStudentId;

    @FXML
    private TableColumn<?, ?> colStudentName;

    @FXML
    private Label lblStudentCount;

    @FXML
    private TableView<?> tblStudents;

    @FXML
    private TextField txtSearchStudent;

    @FXML
    void btnAddStudentOnAction(ActionEvent event) {

    }

    @FXML
    void btnClearSearchOnAction(ActionEvent event) {

    }

    @FXML
    void btnDeleteStudentOnAction(ActionEvent event) {

    }

    @FXML
    void btnSearchStudentOnAction(ActionEvent event) {

    }

    @FXML
    void btnUpdateStudentOnAction(ActionEvent event) {

    }

    @FXML
    void btnViewStudentOnAction(ActionEvent event) {

    }

}
