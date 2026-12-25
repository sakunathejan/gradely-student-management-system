package controller;

import database.DBConnection;
import database.DatabaseConfig;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.StackPane;
import javafx.stage.Modality;
import javafx.stage.Stage;
import model.StudentModel;

import java.io.IOException;
import java.sql.*;

public class StudentManagementController {

    @FXML
    private StackPane contentArea;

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

    // Database Connection
    Connection conn = DBConnection.getInstance().getConnetion();

    public StudentManagementController() throws SQLException, ClassNotFoundException {
    }

    @FXML
    void btnAddStudentOnAction(ActionEvent event) throws IOException, SQLException, ClassNotFoundException {
       openAddStudentForm();
       loadStudents();

    }

    @FXML
    void btnClearSearchOnAction(ActionEvent event) {

    }

    boolean isSuccess;
    @FXML
    void btnDeleteStudentOnAction(ActionEvent event) throws SQLException, IOException, ClassNotFoundException {
        String searchStudentTextStudentID = txtSearchStudent.getText();

        if(searchStudentTextStudentID.isEmpty()){
            return;
        }

        String deleteSQL = "DELETE FROM student WHERE Registration_Number=?";

        PreparedStatement pstm = conn.prepareStatement(deleteSQL);

        pstm.setString(1, searchStudentTextStudentID);

        int result = pstm.executeUpdate();

        if(result > 0){
            isSuccess = true;
            showStudentNotFoundPopup(searchStudentTextStudentID);
            loadStudents();
            txtSearchStudent.clear();
        }else{
            isSuccess=false;
            showStudentNotFoundPopup(searchStudentTextStudentID);
        }
    }

    @FXML
    void btnSearchStudentOnAction(ActionEvent event) {

    }

    @FXML
    void btnUpdateStudentOnAction(ActionEvent event) {

    }

    @FXML
    void btnViewStudentOnAction(ActionEvent event) throws SQLException, ClassNotFoundException, IOException {
        loadStudents();
    }

    private void showStudentNotFoundPopup(String registrationNumber)throws IOException {
        Parent root;

        if(isSuccess){
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/ShowStudentDeletedPopup.fxml"));

            root = loader.load();

            ShowStudentDeletedPopup deleteSuccess = loader.getController();

            deleteSuccess.setStudentID(registrationNumber);

        }else{
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/StudentIDNotFoundPopUp.fxml"));

            root = loader.load();

            StudentIDNotFoundPopUp popupController = loader.getController();

            popupController.setStudentID(registrationNumber);
        }

        Stage popupStage = new Stage();

        Stage ownerStage = (Stage) btnDeleteStudent.getScene().getWindow();

        popupStage.initOwner(ownerStage);
        popupStage.initModality(Modality.APPLICATION_MODAL);

        popupStage.setScene(new Scene(root));

        popupStage.showAndWait();
    }

    private void loadStudents() throws SQLException, ClassNotFoundException, IOException {

        Statement statement = conn.createStatement();

        ResultSet resultset = statement.executeQuery("SELECT * FROM student " +
                                                         "ORDER BY CAST(SUBSTRING(Registration_Number,5,3) AS UNSIGNED) ASC," +
                                                            "CAST(RIGHT(Registration_Number , 3) AS UNSIGNED) ASC");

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

        colRegistrationNumber.setCellValueFactory(new PropertyValueFactory<>("studentID"));
        colStudentName.setCellValueFactory(new PropertyValueFactory<>("studentName"));
        colStudentNIC.setCellValueFactory(new PropertyValueFactory<>("studentNIC"));
        colPRFMarks.setCellValueFactory(new PropertyValueFactory<>("prfMarks"));
        colDBMSMarks.setCellValueFactory(new PropertyValueFactory<>("dbmsMarks"));
        colDOB.setCellValueFactory(new PropertyValueFactory<>("dob"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        colTele.setCellValueFactory(new PropertyValueFactory<>("tele"));


        tblStudents.setItems(studentList);



        System.out.println(studentList.toArray().length);


    }

    private void openAddStudentForm() throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/AddStudent.fxml"));

        Parent root = loader.load();

        Stage stageAddStudent = new Stage();

        stageAddStudent.initOwner(btnAddStudent.getScene().getWindow());
        stageAddStudent.initModality(Modality.APPLICATION_MODAL);

        stageAddStudent.setScene(new Scene(root));

        stageAddStudent.showAndWait();


    }
}
