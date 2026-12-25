package controller;

import database.DBConnection;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import model.StudentModel;

import java.net.URL;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.ResourceBundle;

public class AddStudentController implements Initializable {

    //Database Connection
    Connection conn = DBConnection.getInstance().getConnetion();
    @FXML
    private Button btnCancel;
    @FXML
    private Button btnSaveStudent;
    @FXML
    private DatePicker dpDOB;
    @FXML
    private TextField txtDBMSMarks;
    @FXML
    private TextField txtEmail;
    @FXML
    private TextField txtPRFMarks;
    @FXML
    private TextField txtRegistrationNumber;
    @FXML
    private TextField txtStudentNIC;
    @FXML
    private TextField txtStudentName;
    @FXML
    private TextField txtTele;
    @FXML
    private ComboBox<String> cmbBatch;
    @FXML
    private ComboBox<String> cmbLectureMode;
    private StudentModel studentID;

    public AddStudentController() throws SQLException, ClassNotFoundException {
    }

    @FXML
    void btnCancelOnAction(ActionEvent event) {

    }

    @FXML
    boolean btnSaveStudentOnAction(ActionEvent event) throws SQLException {
        String regNum = txtRegistrationNumber.getText();
        String studentName = txtStudentName.getText();
        String studentNIC = txtStudentNIC.getText();
        Date dob = Date.valueOf(dpDOB.getValue());
        String email = txtEmail.getText();
        String tele = txtTele.getText();
        String prfMarks = txtPRFMarks.getText();
        String dbmsMarks = txtDBMSMarks.getText();

        int setPrfMarks = 0;
        int setDbmsMarks = 0;

        String sql = "INSERT INTO student VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        PreparedStatement pstm = conn.prepareStatement(sql);

        if (prfMarks.equals("")) {
            setPrfMarks = -2;
        } else if (dbmsMarks.equals("")) {
            setDbmsMarks = -2;
        }

        pstm.setString(1, regNum);
        pstm.setString(2, studentName);
        pstm.setString(3, studentNIC);
        pstm.setInt(4, setPrfMarks);
        pstm.setInt(5, setDbmsMarks);
        pstm.setString(6, dob.toString());
        pstm.setString(7, email);
        pstm.setString(8, tele);


        int result = pstm.executeUpdate();

        Stage stage = (Stage) btnSaveStudent.getScene().getWindow();
        stage.close();

        return result > 0;
    }

    // Method to set values to the batch combo box
    private void setBatchComboBoxValues() throws SQLException {

        String sql = "SELECT batch_name FROM batch";

        Statement statement = conn.createStatement();

        ResultSet result = statement.executeQuery(sql);

        ObservableList<String> comboOptions = FXCollections.observableArrayList();

        while (result.next()) {
            String[] batchName = result.getString("batch_name").split(",");
            comboOptions.add(batchName[0]);
        }
        cmbBatch.getItems().addAll(comboOptions);
        cmbBatch.setValue(comboOptions.get(0));
    }

    // Method to set values to the lecture combo box
    private void setLectureComboBoxValues() throws SQLException {
        cmbLectureMode.getItems().addAll("PHYSICAL", "ONLINE");
        cmbLectureMode.setValue("PHYSICAL");

        generateRegistrationNumber();

        cmbLectureMode.valueProperty().addListener(((observable, oldValue, newValue) -> {
            if (newValue != null) {
                try {
                    generateRegistrationNumber();
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
            }
        }));
    }

    // Method to generate the reg number of the students
    public void generateRegistrationNumber() throws SQLException {

        String mode = cmbLectureMode.getValue();

        String prefix = mode.equals("PHYSICAL") ? "PR" : "OR";
        String intakeYear = Integer.toString(LocalDate.now().getYear()).substring(2, 4);
        ArrayList<String> studentID = loadStudentID();

        int count =0;
        int batchNum=0;
        int batchNoCombo = Integer.parseInt(cmbBatch.getValue());
        String newSequence ="";
        for (int i = 0; i < studentID.size(); i++) {

            batchNum = Integer.parseInt(studentID.get(i).substring(4, 7));

            if (batchNum == batchNoCombo) {
                count++;
            }

        }

        if(count < 100){
            newSequence = "0" + count++;
        }else{
            newSequence = "" + count++;
        }

        String formatId = prefix + intakeYear + batchNoCombo + newSequence;
        txtRegistrationNumber.setText(formatId);

        System.out.println(count);
        System.out.println(formatId);
    }

    // Method to load the student ids
    private ArrayList<String> loadStudentID() throws SQLException {
        String sql = "SELECT Registration_Number FROM student";

        ArrayList<String> studentID = new ArrayList<>();

        Statement statement = conn.createStatement();

        ResultSet rst = statement.executeQuery(sql);


        while (rst.next()) {
            String id = rst.getString("registration_number");

            studentID.add(id);

            System.out.println(id);
        }

        return studentID;
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        try {
            setBatchComboBoxValues();
            setLectureComboBoxValues();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        cmbBatch.valueProperty().addListener((((observable, oldValue, newValue) -> {
            try {
                generateRegistrationNumber();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        })));
    }
}
