package lk.ijse.education.controller;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import lk.ijse.education.bo.BOFactory;
import lk.ijse.education.bo.BOTypes;
import lk.ijse.education.bo.custom.StudentBO;
import lk.ijse.education.bo.exception.DuplicateException;
import lk.ijse.education.dao.custom.StudentDAO;
import lk.ijse.education.dto.StudentDTO;
import lk.ijse.education.dto.tm.StudentTM;
import lk.ijse.education.entity.Student;
import lk.ijse.education.model.StudentModel;

import javafx.scene.input.MouseEvent;
import java.net.URL;
import java.sql.Date;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;
import java.util.ResourceBundle;



public class StudentPageController implements Initializable {
    private final StudentBO studentBO = BOFactory.getInstance().getBO(BOTypes.STUDENT);

    String NAME_PATTERN = "^[A-Za-z ]{3,50}$";
    String NIC_PATTERN = "^[0-9]{9}[vVxX]$|^[0-9]{12}$";
    String PHONE_PATTERN = "^(0\\d{9})$";


    @FXML
    private TableColumn<StudentTM,String> colAddress;

    @FXML
    private TableColumn<StudentTM,String> colDOB;

    @FXML
    private TableColumn<StudentTM,String> colID;

    @FXML
    private TableColumn<StudentTM,String> colNIC;

    @FXML
    private TableColumn<StudentTM,String> colName;

    @FXML
    private TableColumn<StudentTM,String> colTelephone;

    @FXML
    private DatePicker dateDOB;

    @FXML
    private TableView<StudentTM> tblStudents;

    @FXML
    private TextField txtAddress;

    @FXML
    private TextField txtStudID;

    @FXML
    private TextField txtNIC;

    @FXML
    private TextField txtName;

    @FXML
    private TextField txtTelephone;

    @FXML
    public void handleDelete(ActionEvent event) throws SQLException, ClassNotFoundException {
        String id = txtStudID.getText();
        try {
            studentBO.deleteStudent(id);
            resetPage();
            new Alert(Alert.AlertType.INFORMATION, "Student deleted successfully").show();
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }
    }

    @FXML
    void handleSave(ActionEvent event) throws SQLException, ClassNotFoundException {


            String ID = txtStudID.getText();
            String name = txtName.getText().trim();
            Date DOB = Date.valueOf(dateDOB.getValue());
            String address = txtAddress.getText().trim();
            String NIC = txtNIC.getText().trim();
            String telephone = txtTelephone.getText().trim();


//            String NAME_PATTERN = "^[A-Za-z ]{3,50}$";
//            String NIC_PATTERN = "^[0-9]{9}[vVxX]$|^[0-9]{12}$";
//            String PHONE_PATTERN = "^(0\\d{9})$";

            boolean isValidName = name.matches(NAME_PATTERN);
            boolean isValidNIC = NIC.matches(NIC_PATTERN);
            boolean isValidTelephone = telephone.matches(PHONE_PATTERN);

            // Reset styles
            txtName.setStyle("-fx-text-fill: black;");
            txtNIC.setStyle("-fx-text-fill: black;");
            txtTelephone.setStyle("-fx-text-fill: black;");

            // Apply red if invalid
            if (!isValidName) txtName.setStyle("-fx-text-fill: red;");
            if (!isValidNIC) txtNIC.setStyle("-fx-text-fill: red;");
            if (!isValidTelephone) txtTelephone.setStyle("-fx-text-fill: red;");


            StudentDTO studentDTO = new StudentDTO(ID, name, DOB, address, NIC, telephone);

            if (isValidName && isValidNIC && isValidTelephone) {
                try {
                    studentBO.saveStudent(studentDTO);
                    resetPage();
                    new Alert(Alert.AlertType.INFORMATION, "Student saved successfully").show();
                } catch (Exception e) {
                    e.printStackTrace();
                    new Alert(Alert.AlertType.ERROR, "Fail to save student").show();
                }
            }
    }


    @FXML
    void handleSearch(ActionEvent event) {
        String ID = txtStudID.getText();
        try {
            StudentDTO student = studentBO.searchStudent(ID);
            if (student != null) {
                txtName.setText(student.getStudName());
                dateDOB.setValue(student.getDOB().toLocalDate());
                txtAddress.setText(student.getStudAddress());
                txtNIC.setText(student.getNIC());
                txtTelephone.setText(student.getTelephone());

                btnSave.setDisable(true);
                btnUpdate.setDisable(false);
                btnDelete.setDisable(false);

            }
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }
    }


    @FXML
    void handleUpdate(ActionEvent event) {

            String ID = txtStudID.getText();
            String name = txtName.getText();
            Date DOB = Date.valueOf(dateDOB.getValue());
            String Address = txtAddress.getText();
            String NIC = txtNIC.getText();
            String Telephone = txtTelephone.getText();

            // Validation patterns
//            String NAME_PATTERN = "^[A-Za-z ]{3,50}$";
//            String NIC_PATTERN = "^[0-9]{9}[vVxX]$|^[0-9]{12}$";
//            String PHONE_PATTERN = "^(0\\d{9})$";

            boolean isValidName = name.matches(NAME_PATTERN);
            boolean isValidNIC = NIC.matches(NIC_PATTERN);
            boolean isValidTelephone = Telephone.matches(PHONE_PATTERN);

            // Reset styles to default
            txtName.setStyle("-fx-text-fill: black;");
            txtNIC.setStyle("-fx-text-fill: black;");
            txtTelephone.setStyle("-fx-text-fill: black;");

            // Highlight invalid fields
            if (!isValidName) txtName.setStyle("-fx-text-fill: red;");
            if (!isValidNIC) txtNIC.setStyle("-fx-text-fill: red;");
            if (!isValidTelephone) txtTelephone.setStyle("-fx-text-fill: red;");

            // If any invalid input, show alert and stop update
            if (!isValidName || !isValidNIC || !isValidTelephone) {
                new Alert(Alert.AlertType.ERROR, "Please correct the highlighted fields before updating.").show();
                return;
            }

            // Create DTO and update
            StudentDTO studentDTO = new StudentDTO(ID, name, DOB, Address, NIC, Telephone);
            try {
                studentBO.updateStudent(studentDTO);
                resetPage();
                new Alert(Alert.AlertType.INFORMATION, "Student updated successfully").show();
            } catch (Exception e) {
                e.printStackTrace();
                new Alert(Alert.AlertType.ERROR, "Failed to update student").show();
            }
    }

    @FXML public Button btnDelete;
    @FXML public Button btnSave;
    @FXML public Button btnSearch;
    @FXML public Button btnUpdate;


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        colID.setCellValueFactory(new PropertyValueFactory<>("studID"));
        colName.setCellValueFactory(new PropertyValueFactory<>("studName"));
        colDOB.setCellValueFactory(new PropertyValueFactory<>("DOB"));
        colAddress.setCellValueFactory(new PropertyValueFactory<>("studAddress"));
        colNIC.setCellValueFactory(new PropertyValueFactory<>("NIC"));
        colTelephone.setCellValueFactory(new PropertyValueFactory<>("telephone"));
        try {
            resetPage();
        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage(), ButtonType.OK).show();
        }
    }

    private void resetPage() throws SQLException, ClassNotFoundException {
        loadNextID();
        loadTableData();

        btnDelete.setDisable(true);
        btnUpdate.setDisable(true);

        btnSave.setDisable(false);

        txtStudID.setText(studentBO.loadNextID());
        txtName.setText("");
        dateDOB.setValue(null);
        txtAddress.setText("");
        txtNIC.setText("");
        txtTelephone.setText("");
    }

    private void loadTableData() throws SQLException, ClassNotFoundException {
        try {
            tblStudents.setItems(FXCollections.observableList(
                    studentBO.getAllStudent().stream().map(studentDTO ->
                            new StudentTM(
                                    studentDTO.getStudID(),
                                    studentDTO.getStudName(),
                                    studentDTO.getDOB(),
                                    studentDTO.getStudAddress(),
                                    studentDTO.getNIC(),
                                    studentDTO.getTelephone()
                            )).toList()));
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, e.getMessage(), ButtonType.OK).show();
        }
    }

    private void loadNextID() throws SQLException, ClassNotFoundException {
         studentBO.loadNextID();
    }

    public void onClickTable(MouseEvent mouseEvent) {
        StudentTM selectedItem = tblStudents.getSelectionModel().getSelectedItem();

        if (selectedItem != null) {
            txtStudID.setText(selectedItem.getStudID());
            txtName.setText(selectedItem.getStudName());
            dateDOB.setValue(selectedItem.getDOB().toLocalDate());
            txtAddress.setText(selectedItem.getStudAddress());
            txtNIC.setText(selectedItem.getNIC());
            txtTelephone.setText(selectedItem.getTelephone());

            btnSave.setDisable(true);

            btnUpdate.setDisable(false);
            btnDelete.setDisable(false);
        }
    }
}

