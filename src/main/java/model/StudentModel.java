package model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StudentModel {
    private String studentID;
    private String studentName;
    private String studentNIC;
    private int prfMarks;
    private int dbmsMarks;
    private String dob;
    private String email;
    private String tele;
}
