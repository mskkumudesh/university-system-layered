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
import lk.ijse.education.bo.custom.DepartmentBO;
import lk.ijse.education.bo.custom.EmployeeBO;
import lk.ijse.education.bo.custom.SalaryBO;
import lk.ijse.education.dto.EmployeeDTO;
import lk.ijse.education.dto.tm.EmployeeTM;

import java.net.URL;
import java.sql.Date;
import java.sql.SQLException;
import java.util.Optional;
import java.util.ResourceBundle;

public class EmployeePageController implements Initializable {
    private final EmployeeBO employeeBO = BOFactory.getInstance().getBO(BOTypes.EMPLOYEE);
    private final DepartmentBO departmentBO = BOFactory.getInstance().getBO(BOTypes.DEPARTMENT);
    private final SalaryBO salaryBO = BOFactory.getInstance().getBO(BOTypes.SALARY);
    @FXML
    private Button btnDelete;

    @FXML
    private Button btnSave;

    @FXML
    private Button btnSearch;

    @FXML
    private Button btnUpdate;

    @FXML
    private ChoiceBox<String> choiceBox2;

    @FXML
    private ChoiceBox<String> choiceBoxDepartID;

    @FXML
    private ChoiceBox<String> choiceBoxRole;

    @FXML
    private TableColumn<EmployeeTM, String> col2;

    @FXML
    private TableColumn<EmployeeTM, String> colAddress;

    @FXML
    private TableColumn<EmployeeTM, String> colDOB;

    @FXML
    private TableColumn<EmployeeTM, String> colDepartID;

    @FXML
    private TableColumn<EmployeeTM, String> colID;

    @FXML
    private TableColumn<EmployeeTM, String> colName;

    @FXML
    private TableColumn<EmployeeTM, String> colRole;

    @FXML
    private TableColumn<EmployeeTM, String> colTelephone;

    @FXML
    private DatePicker dateDOB;

    @FXML
    private TableView<EmployeeTM> tblEmployee;

    @FXML
    private TextField txtAddress;

    @FXML
    private TextField txtName;

    @FXML
    private TextField txtTelephone;
    @FXML
    private Label lblLastPaid;
    @FXML
    private Label lblEmployeeID;


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        choiceBox2.getItems().addAll("Mr","Mrs");
        loadDepartmentIDs();
        choiceBoxRole.getItems().addAll("Lecturer","Manager","Driver","Cleaner");

        colID.setCellValueFactory(new PropertyValueFactory<>("employeeID"));
        col2.setCellValueFactory(new PropertyValueFactory<>("employeeTitle"));
        colName.setCellValueFactory(new PropertyValueFactory<>("employeeName"));
        colDepartID.setCellValueFactory(new PropertyValueFactory<>("departmentID"));
        colRole.setCellValueFactory(new PropertyValueFactory<>("jobRoll"));
        colDOB.setCellValueFactory(new PropertyValueFactory<>("DOB"));
        colTelephone.setCellValueFactory(new PropertyValueFactory<>("telephoneNo"));
        colAddress.setCellValueFactory(new PropertyValueFactory<>("employeeAddress"));
        try {
            resetPage();
        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage(), ButtonType.OK).show();
        }

    }
    public void resetPage() throws Exception {
        loadNextID();
        loadTableData();
    }
    private void loadNextID() throws SQLException, ClassNotFoundException {
        String nextID = employeeBO.loadNextID();
        lblEmployeeID.setText(nextID);

    }
    private void loadTableData() throws SQLException, ClassNotFoundException {
        tblEmployee.setItems(FXCollections.observableList(
                employeeBO.getAllEmployee().stream().map(employeeDTO ->new EmployeeTM(
                        employeeDTO.getEmployeeID(),
                        employeeDTO.getEmployeeTitle(),
                        employeeDTO.getEmployeeName(),
                        employeeDTO.getDepartmentID(),
                        employeeDTO.getJobRoll(),
                        employeeDTO.getDOB(),
                        employeeDTO.getTelephoneNo(),
                        employeeDTO.getEmployeeAddress()
                )).toList()));
    }
    private void loadDepartmentIDs() {
        try {
            for (var dto : departmentBO.getAllDepartments()) {
                choiceBoxDepartID.getItems().add(dto.getDepartName());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    @FXML
    void handleDelete(ActionEvent event) throws SQLException, ClassNotFoundException {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION,"Are You Sure?", ButtonType.YES, ButtonType.NO);
        Optional<ButtonType> result = alert.showAndWait();
        if (result.isPresent()&&result.get() == ButtonType.YES) {

            String employeeID = lblEmployeeID.getText();
            employeeBO.deleteEmployee(employeeID);
            new Alert(Alert.AlertType.INFORMATION, "Employee deleted successfully").show();

        }

    }

    @FXML
    void handleSave(ActionEvent event) throws Exception {

            String id = lblEmployeeID.getText();
            String title = choiceBox2.getValue();
            String name = txtName.getText();
            String departName = choiceBoxDepartID.getValue();
            String departID = departmentBO.getDepartID(departName);
            String role = choiceBoxRole.getValue();
            Date DOB = Date.valueOf(dateDOB.getValue());
            String telephone = txtTelephone.getText();
            String address = txtAddress.getText();

            EmployeeDTO employeeDTO = new EmployeeDTO(id,title,name,departID,role,DOB,telephone,address);
            employeeBO.saveEmployee(employeeDTO);
            new Alert(Alert.AlertType.INFORMATION, "Employee saved successfully").show();

    }

    @FXML
    void handleSearch(ActionEvent event) {
        String employeeID = lblEmployeeID.getText();
        try {
            EmployeeDTO employee = employeeBO.searchEmployee(employeeID);
            if (employee != null) {
                btnSave.setDisable(true);
                btnDelete.setDisable(false);
                btnUpdate.setDisable(false);

                lblEmployeeID.setText(employee.getEmployeeID());
                choiceBox2.setValue(employee.getEmployeeTitle());
                txtName.setText(employee.getEmployeeName());
                choiceBoxDepartID.setValue(employee.getDepartmentID());
                choiceBoxRole.setValue(employee.getJobRoll());
                dateDOB.setValue(employee.getDOB().toLocalDate());
                txtAddress.setText(employee.getEmployeeAddress());
                txtTelephone.setText(employee.getTelephoneNo());
                setLastPaidFromEmployeeID(employee.getEmployeeID());
            }else{
                new Alert(Alert.AlertType.WARNING, "Employee not found").show();
            }
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Employee could not be found").show();
        }
    }

    @FXML
    void handleUpdate(ActionEvent event) throws SQLException, ClassNotFoundException {
            String id = lblEmployeeID.getText();
            String title = choiceBox2.getValue();
            String name = txtName.getText();
            String departID = choiceBoxDepartID.getValue();
            String role = choiceBoxRole.getValue();
            Date DOB = Date.valueOf(dateDOB.getValue());
            String telephone = txtTelephone.getText();
            String address = txtAddress.getText();

            EmployeeDTO employeeDTO = new EmployeeDTO(id,title,name,departID,role,DOB,telephone,address);
            employeeBO.updateEmployee(employeeDTO);
            new Alert(Alert.AlertType.INFORMATION, "Employee updated successfully").show();

    }
    public void onClickTable(MouseEvent mouseEvent) {
        EmployeeTM selectedItem = tblEmployee.getSelectionModel().getSelectedItem();
        if (selectedItem != null) {
            lblEmployeeID.setText(selectedItem.getEmployeeID());
            choiceBox2.setValue(selectedItem.getEmployeeTitle());
            txtName.setText(selectedItem.getEmployeeName());
            choiceBoxDepartID.setValue(selectedItem.getDepartmentID());
            choiceBoxRole.setValue(selectedItem.getJobRoll());
            dateDOB.setValue(selectedItem.getDOB().toLocalDate());
            txtTelephone.setText(selectedItem.getTelephoneNo());
            txtAddress.setText(selectedItem.getEmployeeAddress());
            setLastPaidFromEmployeeID(selectedItem.getEmployeeID());


            btnSave.setDisable(true);
            btnDelete.setDisable(false);
            btnUpdate.setDisable(false);
        }
    }
    private void setLastPaidFromEmployeeID(String employeeID) {
        try {
            var dto = salaryBO.getLastPaidFromEmployeeID(employeeID);
            if (dto != null) {
                lblLastPaid.setText(dto.getMonth());
            } else {
                lblLastPaid.setText("N/A");
            }
        } catch (Exception e) {
            e.printStackTrace();
            lblLastPaid.setText("Error");
        }
    }
}
