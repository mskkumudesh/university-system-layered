package lk.ijse.education.controller;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import lk.ijse.education.bo.BOFactory;
import lk.ijse.education.bo.BOTypes;
import lk.ijse.education.bo.custom.EmployeeBO;
import lk.ijse.education.bo.custom.ModuleBO;
import lk.ijse.education.dto.ModuleDTO;

import java.net.URL;
import java.sql.SQLException;
import java.util.ResourceBundle;

public class ModuleDetailsPageController implements Initializable {
    private final ModuleBO moduleBO = BOFactory.getInstance().getBO(BOTypes.MODULE);
    private final EmployeeBO employeeBO = BOFactory.getInstance().getBO(BOTypes.EMPLOYEE);

    @FXML
    private Label lbl;

    @FXML
    private Label lblLecturer;

    @FXML
    private Label lblModuleID;

    @FXML
    private Label lblModuleName;

    @FXML
    private Label lblModuleNo;

    @FXML
    private Label lblSemester;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

    }

    public void setModuleIDs(String moduleID) throws SQLException, ClassNotFoundException {
        ModuleDTO module = moduleBO.searchModule(moduleID);
        if (module != null) {
            lblModuleID.setText(module.getModuleID());
            lblModuleName.setText(module.getModuleName());
            lblModuleNo.setText(String.valueOf(module.getModuleNo()));
            lblSemester.setText(module.getSemNo());
            lbl.setText(moduleBO.getCourseNameByModuleID(module.getModuleID())+"-"+moduleBO.getBadgeIDByModule(module.getModuleID()));
            String lectureID =moduleBO.getLecturerIDByModuleID(module.getModuleID());
            lblLecturer.setText(employeeBO.getLecturerName(lectureID));
        } else {
            lblModuleID.setText("Not found");
        }
    }
}
