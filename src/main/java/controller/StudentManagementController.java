package controller;

import database.DatabaseConfig;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import model.StudentModel;

import java.sql.*;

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
    private TableColumn<?, ?> colDBMSMarks;

    @FXML
    private TableColumn<?, ?> colDOB;

    @FXML
    private TableColumn<?, ?> colEmail;

    @FXML
    private TableColumn<?, ?> colPRFMarks;

    @FXML
    private TableColumn<?, ?> colRegistrationNumber;

    @FXML
    private TableColumn<?, ?> colStudentNIC;

    @FXML
    private TableColumn<?, ?> colStudentName;

    @FXML
    private TableColumn<?, ?> colTele;

    @FXML
    private Label lblSelectedStudent;

    @FXML
    private Label lblStudentCount;

    @FXML
    private TableView tblStudents;

    @FXML
    private TextField txtSearchStudent;

    @FXML
    void btnAddStudentOnAction(ActionEvent event) {

    }

    @FXML
    void btnClearSearchOnAction(ActionEvent event) {

    }

    @FXML
    void btnDeleteStudentOnAction(ActionEvent event) throws SQLException {
        deleteStudent();
    }

    @FXML
    void btnSearchStudentOnAction(ActionEvent event) {

    }

    @FXML
    void btnUpdateStudentOnAction(ActionEvent event) {

    }

    String[] studentIdArray = new String[0];
    @FXML
    void btnViewStudentOnAction(ActionEvent event) throws SQLException {
        Connection connection = DriverManager.getConnection(DatabaseConfig.getUrl(), DatabaseConfig.getUsername(),DatabaseConfig.getPassword());

        Statement statement = connection.createStatement();

        ResultSet resultset = statement.executeQuery("SELECT * FROM student");

        ObservableList<StudentModel> studentList = FXCollections.observableArrayList();

        while(resultset.next()){
            studentList.add(new StudentModel(
               resultset.getString(1),
               resultset.getString(2),
               resultset.getString(3),
               resultset.getInt(4),
               resultset.getInt(5),
               resultset.getString(6),
               resultset.getString(7),
               resultset.getString(8)
            ));


        }

        studentList.forEach(student -> {
                extendArray();
                studentIdArray[studentIdArray.length -1] = student.getStudentID();
        });

        colRegistrationNumber.setCellValueFactory(new PropertyValueFactory<>("studentID"));
        colStudentName.setCellValueFactory(new PropertyValueFactory<>("studentName"));
        colStudentNIC.setCellValueFactory(new PropertyValueFactory<>("studentNIC"));
        colPRFMarks.setCellValueFactory(new PropertyValueFactory<>("prfMarks"));
        colDBMSMarks.setCellValueFactory(new PropertyValueFactory<>("dbmsMarks"));
        colDOB.setCellValueFactory(new PropertyValueFactory<>("dob"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        colTele.setCellValueFactory(new PropertyValueFactory<>("tele"));

        tblStudents.setItems(studentList);


    }

    private void deleteStudent() throws SQLException {

        String searchStudentTextStudentID = txtSearchStudent.getText();

        String deleteSQL = "DELETE FROM student WHERE Registration_Number=?";

        Connection conn = DriverManager.getConnection(DatabaseConfig.getUrl(),DatabaseConfig.getUsername(),DatabaseConfig.getPassword());

        PreparedStatement pstm = conn.prepareStatement(deleteSQL);

        System.out.println(searchStudentTextStudentID);

        for(int i=0; i<studentIdArray.length;i++){
            if(studentIdArray[i].equals(searchStudentTextStudentID)){
                pstm.setString(1, searchStudentTextStudentID);
            }else{
                System.out.println("havent found");
                break;
            }
        }

    }

    private void extendArray(){
        String[] tempStudentIdArray = new String[studentIdArray.length + 1];

        for (int i=0;i<studentIdArray.length;i++){
            tempStudentIdArray[i] = studentIdArray[i];
        }
        studentIdArray = tempStudentIdArray;
    }

}
