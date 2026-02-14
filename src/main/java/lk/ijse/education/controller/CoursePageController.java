package lk.ijse.education.controller;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import lk.ijse.education.bo.BOFactory;
import lk.ijse.education.bo.BOTypes;
import lk.ijse.education.bo.custom.CourseBO;
import lk.ijse.education.bo.custom.DepartmentBO;
import lk.ijse.education.dto.CourseDTO;
import lk.ijse.education.dto.tm.CourseTM;

import java.net.URL;
import java.sql.SQLException;
import java.util.Optional;
import java.util.ResourceBundle;

public class CoursePageController implements Initializable {
    private final CourseBO courseBO = BOFactory.getInstance().getBO(BOTypes.COURSE);
    private final DepartmentBO departmentBO = BOFactory.getInstance().getBO(BOTypes.DEPARTMENT);

    @FXML
    private TableView<CourseTM> tblCourses;
    @FXML
    private TableColumn<CourseTM, String> colID;
    @FXML
    private TableColumn<CourseTM, String> colName;
    @FXML
    private TableColumn<CourseTM, String> colDuration;
    @FXML
    private TableColumn<CourseTM, String> colFee;
    @FXML
    private TableColumn<CourseTM, String> colSemesters;
    @FXML
    private TableColumn<CourseTM, String> colDepartID;

    @FXML
    private  TextField txtCourseID;
    @FXML
    private  TextField txtName;
    @FXML
    private  TextField txtDuration;
    @FXML
    private  TextField txtFee;
    @FXML
    private  TextField txtSemesters;
    @FXML
    private  ChoiceBox<String> cbDepartID;

    @FXML
    private  Button btnDelete;
    @FXML
    private  Button btnSave;
    @FXML
    private  Button btnSearch;
    @FXML
    private  Button btnUpdate;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        loadDepartmentIDs();
        colID.setCellValueFactory(new PropertyValueFactory<>("courseID"));
        colName.setCellValueFactory(new PropertyValueFactory<>("courseName"));
        colDuration.setCellValueFactory(new PropertyValueFactory<>("Duration"));
        colFee.setCellValueFactory(new PropertyValueFactory<>("Fee"));
        colSemesters.setCellValueFactory(new PropertyValueFactory<>("numberOfSemesters"));
        colDepartID.setCellValueFactory(new PropertyValueFactory<>("departID"));

        try {
            resetPage();
        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage(), ButtonType.OK).show();
        }
    }

    @FXML
    void handleSave(ActionEvent event) {
        try {
            String id = txtCourseID.getText();
            String name = txtName.getText();
            String duration = txtDuration.getText();
            String fee = txtFee.getText();
            String semesters = txtSemesters.getText();
            String deptID = cbDepartID.getValue();

            if (!validateInputs(name, duration, fee, semesters)) return;

            CourseDTO course = new CourseDTO(id, name, duration, semesters, deptID, Double.valueOf(fee));
            courseBO.saveCourse(course);
                resetPage();
                new Alert(Alert.AlertType.INFORMATION, "Course saved successfully").show();
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Error saving course").show();
        }
    }

    @FXML
    void handleUpdate(ActionEvent event) {
        try {
            String id = txtCourseID.getText();
            String name = txtName.getText().trim();
            String duration = txtDuration.getText().trim();
            String fee = txtFee.getText().trim();
            String semesters = txtSemesters.getText().trim();
            String deptID = cbDepartID.getValue().trim();

            if (!validateInputs(name, duration, fee, semesters)) return;

            CourseDTO course = new CourseDTO(id, name, duration, semesters, deptID, Double.valueOf(fee));
             courseBO.updateCourse(course);
                resetPage();
                new Alert(Alert.AlertType.INFORMATION, "Course updated successfully").show();
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Error updating course").show();
        }
    }

    @FXML
    void handleDelete(ActionEvent event) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Are you sure?", ButtonType.YES, ButtonType.NO);
        Optional<ButtonType> result = alert.showAndWait();

        if (result.isPresent() && result.get() == ButtonType.YES) {
            try {
                String id = txtCourseID.getText();
                courseBO.deleteCourse(id);

                    resetPage();
                    new Alert(Alert.AlertType.INFORMATION, "Course deleted successfully").show();
            } catch (Exception e) {
                e.printStackTrace();
                new Alert(Alert.AlertType.ERROR, "Error deleting course").show();
            }
        }
    }

    @FXML
    void handleSearch(ActionEvent event) {
        try {
            String id = txtCourseID.getText();
            CourseDTO courseDTO = courseBO.searchCourse(id);

                txtName.setText(courseDTO.getCourseName());
                txtDuration.setText(courseDTO.getDuration());
                txtFee.setText(String.valueOf(courseDTO.getFee()));
                txtSemesters.setText(String.valueOf(courseDTO.getNumberOfSemesters()));
                cbDepartID.setValue(courseDTO.getDepartID());

                btnSave.setDisable(true);
                btnUpdate.setDisable(false);
                btnDelete.setDisable(false);
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Error searching course").show();
        }
    }

    private void resetPage() throws SQLException, ClassNotFoundException {


        btnSave.setDisable(false);
        btnUpdate.setDisable(true);
        btnDelete.setDisable(true);

        txtCourseID.clear();
        txtName.clear();
        txtDuration.clear();
        txtFee.clear();
        txtSemesters.clear();
        cbDepartID.setValue(null);
        loadNextID();
        loadTableData();
    }

    private void loadTableData() throws SQLException, ClassNotFoundException {
        tblCourses.setItems(FXCollections.observableList(
                courseBO.getCourseList().stream().map(c ->
                        new CourseTM(
                                c.getCourseID(),
                                c.getCourseName(),
                                c.getDuration(),
                                c.getNumberOfSemesters(),
                                c.getDepartID(),
                                c.getFee()
                        )).toList()));
    }

    private void loadNextID() throws SQLException, ClassNotFoundException {
        String lastID = courseBO.loadNextID();
       txtCourseID.setText(lastID);
    }

    private boolean validateInputs(String name, String duration, String fee, String semesters) {
        String NAME_PATTERN = "^[A-Za-z0-9 ]{3,50}$";
        boolean isValidName = name.matches(NAME_PATTERN);
        boolean isValidFee = fee.matches("^\\d+(\\.\\d{1,2})?$");
        boolean isValidSemesters = semesters.matches("^\\d+$");

        txtName.setStyle("-fx-text-fill: black;");
        txtFee.setStyle("-fx-text-fill: black;");
        txtSemesters.setStyle("-fx-text-fill: black;");

        if (!isValidName) txtName.setStyle("-fx-text-fill: red;");
        if (!isValidFee) txtFee.setStyle("-fx-text-fill: red;");
        if (!isValidSemesters) txtSemesters.setStyle("-fx-text-fill: red;");

        if (!isValidName || !isValidFee || !isValidSemesters) {
            new Alert(Alert.AlertType.ERROR, "Please correct the highlighted fields.").show();
            return false;
        }

        return true;
    }

    @FXML
    public void onClickTable(MouseEvent mouseEvent) {
        CourseTM selected = tblCourses.getSelectionModel().getSelectedItem();

        if (selected != null) {
            txtCourseID.setText(selected.getCourseID());
            txtName.setText(selected.getCourseName());
            txtDuration.setText(selected.getDuration());
            txtFee.setText(String.valueOf(selected.getFee()));
            txtSemesters.setText(String.valueOf(selected.getNumberOfSemesters()));
            cbDepartID.setValue(selected.getDepartID());

            btnSave.setDisable(true);
            btnUpdate.setDisable(false);
            btnDelete.setDisable(false);
        }
    }
    private void loadDepartmentIDs() {
        try {
            cbDepartID.getItems().clear();

            for (var dto : departmentBO.getAllDepartments()) {
                cbDepartID.getItems().add(dto.getDepartName());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

