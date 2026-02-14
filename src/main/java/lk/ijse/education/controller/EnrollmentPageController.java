package lk.ijse.education.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import lk.ijse.education.bo.BOFactory;
import lk.ijse.education.bo.BOTypes;
import lk.ijse.education.bo.custom.BadgeBO;
import lk.ijse.education.bo.custom.CourseBO;
import lk.ijse.education.bo.custom.EnrollmentBO;
import lk.ijse.education.bo.custom.StudentBO;
import lk.ijse.education.dto.EnrollmentDTO;


import java.net.URL;
import java.sql.SQLException;
import java.sql.Date;
import java.util.ResourceBundle;

public class EnrollmentPageController implements Initializable {
    private final EnrollmentBO enrollmentBO = BOFactory.getInstance().getBO(BOTypes.ENROLLMENT);
    private final StudentBO studentBO = BOFactory.getInstance().getBO(BOTypes.STUDENT);
    private final CourseBO courseBO = BOFactory.getInstance().getBO(BOTypes.COURSE);
    private final BadgeBO badgeBO = BOFactory.getInstance().getBO(BOTypes.BADGE);
    @FXML
    private Label lblRegiDate;
    @FXML
    private ChoiceBox<String> cbCourseID;

    @FXML
    private Label lblRegisterNo;

    @FXML
    private ChoiceBox<String> cbBadgeID;

    @FXML
    private Label txtCourseName;

    @FXML
    private TextField txtStudID;

    @FXML
    void btnRegisterOnAction(ActionEvent event) {
         boolean studIDIsValid = false;
        try {
            for (var dto : studentBO.getAllStudent()) {
                if (dto.getStudID().equals(txtStudID.getText())) {
                    studIDIsValid = true;
                }
            }

        } catch (SQLException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
        try {
            String regiID = lblRegisterNo.getText();
            String studID = txtStudID.getText();
            String courseID = cbCourseID.getValue();
            String courseName = txtCourseName.getText();
            String badgeID = cbBadgeID.getValue();
            Date regiDate = Date.valueOf(lblRegiDate.getText());



            // Reset styles first (clear old red borders)
            txtStudID.setStyle("");
            cbBadgeID.setStyle("");
//            lblRegiDate.setStyle("");

            boolean hasError = false;

            if (regiID == null || regiID.isBlank()) {
                hasError = true;
            }

            if (studID == null || studID.isBlank() || !studIDIsValid) {
                txtStudID.setStyle("-fx-border-color: red;");
                hasError = true;
            }

            if (badgeID == null || badgeID.isBlank()) {
                cbBadgeID.setStyle("-fx-border-color: red;");
                hasError = true;
            }

            if (hasError) {
                new Alert(Alert.AlertType.ERROR, "Please fill all required fields.").show();
                return;
            }

            EnrollmentDTO dto = new EnrollmentDTO(regiID,courseID,courseName,badgeID,studID,regiDate);
            enrollmentBO.saveEnrollment(dto);
                new Alert(Alert.AlertType.INFORMATION, "Student registered successfully").show();
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Something went wrong: " + e.getMessage()).show();
        }




//            txtStudID.setStyle("-fx-text-fill: black;");
//             txtStudID.setStyle("-fx-text-fill: red;");

    }



        @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        lblRegiDate.setText(java.time.LocalDate.now().toString());
        loadCourseIDs();
            try {
                loadNextID();
            } catch (SQLException | ClassNotFoundException e) {
                throw new RuntimeException(e);
            }


            cbCourseID.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                setCourseNameFromCourseID(newValue);
                try {
                    loadBadgeIDs(newValue);
                } catch (SQLException | ClassNotFoundException e) {
                    throw new RuntimeException(e);
                }
            }
        });
    }

    private void loadCourseIDs() {
        try {
            for (var dto : courseBO.getCourseList()) {
                cbCourseID.getItems().add(dto.getCourseID());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void setCourseNameFromCourseID(String courseID) {
        try {
            var dto = courseBO.searchCourse(courseID);
            if (dto != null) {
                txtCourseName.setText(dto.getCourseName());
            } else {
                txtCourseName.setText("N/A");
            }
        } catch (Exception e) {
            e.printStackTrace();
            txtCourseName.setText("Error");
        }
    }
    private void loadNextID() throws SQLException, ClassNotFoundException {
        String lastID = enrollmentBO.loadNextID();
        lblRegisterNo.setText(lastID);
    }
    private void loadBadgeIDs(String courseID) throws SQLException, ClassNotFoundException {
        cbBadgeID.getItems().clear();
        var badgeList = badgeBO.loadBadgeByCourseID(courseID);
        for (var dto : badgeList) {
            cbBadgeID.getItems().add(dto.getBadgeID());
        }
    }
}
