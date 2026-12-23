package controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.sql.SQLException;

public class ShowStudentDeletedPopup {

    @FXML
    private Button btnOK;

    @FXML
    private Label lblStudentID;

    @FXML
    void btnOKOnAction(ActionEvent event) throws SQLException {
        Stage stage = (Stage) btnOK.getScene().getWindow();
        stage.close();

    }

    public void setStudentID(String registrationNumber) {
        lblStudentID.setText("Registration Number: " + registrationNumber);
    }

}
