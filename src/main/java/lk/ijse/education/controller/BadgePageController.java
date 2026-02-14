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
import lk.ijse.education.bo.custom.BadgeBO;
import lk.ijse.education.bo.custom.CourseBO;
import lk.ijse.education.dto.BadgeDTO;
import lk.ijse.education.dto.tm.BadgeTM;

import java.net.URL;
import java.sql.SQLException;
import java.util.Optional;
import java.util.ResourceBundle;

public class BadgePageController implements Initializable {
    private final BadgeBO badgeBO = BOFactory.getInstance().getBO(BOTypes.BADGE);
    private final CourseBO courseBO = BOFactory.getInstance().getBO(BOTypes.COURSE);

    @FXML
    private Button btnDelete;

    @FXML
    private Button btnSave;

    @FXML
    private Button btnSearch;

    @FXML
    private Button btnUpdate;

    @FXML
    private ChoiceBox<String> cbCourseID;

    @FXML
    private TableColumn<BadgeTM, String> colBadgeID;

    @FXML
    private TableColumn<BadgeTM, String> colBadgeNo;

    @FXML
    private TableColumn<BadgeTM, String> colCourseID;

    @FXML
    private TableColumn<BadgeTM, String> colName;

    @FXML
    private Label lblCourseName;

    @FXML
    private TableView<BadgeTM> tblBadges;

    @FXML
    private TextField txtBadgeID;

    @FXML
    private TextField txtBadgeNo;

    @FXML
    void handleDelete(ActionEvent event) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Are you sure?", ButtonType.YES, ButtonType.NO);
        Optional<ButtonType> result = alert.showAndWait();

        if (result.isPresent()&&result.get() == ButtonType.YES) {
            try {
                String badgeID = txtBadgeID.getText();
                badgeBO.deleteBadge(badgeID);
                resetPage();
                new Alert(Alert.AlertType.INFORMATION, "badge deleted successfully").show();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }

    @FXML
    void handleSave(ActionEvent event) throws SQLException, ClassNotFoundException {
        String courseID = cbCourseID.getValue();
        String courseName = lblCourseName.getText();
        String badgeID = txtBadgeID.getText();
        String badgeNo = txtBadgeNo.getText();

        BadgeDTO badgeDTO = new BadgeDTO(courseID, courseName, badgeID, badgeNo);
            badgeBO.saveBadge(badgeDTO);
            resetPage();
            new Alert(Alert.AlertType.INFORMATION, "badge saved successfully").show();
    }

    @FXML
    void handleSearch(ActionEvent event) throws SQLException, ClassNotFoundException {
        String badgeID = txtBadgeID.getText();
        BadgeDTO badge =badgeBO.searchBadge(badgeID);
        if(badge != null){
            cbCourseID.setValue(badge.getCourseID());
            lblCourseName.setText(badge.getCourseName());
            txtBadgeID.setText(badge.getBadgeID());
            txtBadgeNo.setText(badge.getBadgeNo());
        }

    }

    @FXML
    void handleUpdate(ActionEvent event) throws SQLException, ClassNotFoundException {
        String courseID = cbCourseID.getValue();
        String courseName = lblCourseName.getText();
        String badgeID = txtBadgeID.getText();
        String badgeNo = txtBadgeNo.getText();

        BadgeDTO badgeDTO = new BadgeDTO(courseID, courseName, badgeID, badgeNo);
        badgeBO.updateBadge(badgeDTO);
            resetPage();
            new Alert(Alert.AlertType.INFORMATION, "badge updated successfully").show();
    }

    @FXML
    void onClickTable(MouseEvent event) {
        BadgeTM selectedItem = tblBadges.getSelectionModel().getSelectedItem();
        if (selectedItem != null) {
            cbCourseID.setValue(selectedItem.getCourseID());
            lblCourseName.setText(selectedItem.getCourseName());
            txtBadgeID.setText(selectedItem.getBadgeID());
            txtBadgeNo.setText(selectedItem.getBadgeNo());

            btnSave.setDisable(true);
            btnUpdate.setDisable(false);
            btnDelete.setDisable(false);
        }
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        try {
            loadTableData();
            loadCourseIDs();
        } catch (SQLException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
        colCourseID.setCellValueFactory(new PropertyValueFactory<>("courseID"));
        colName.setCellValueFactory(new PropertyValueFactory<>("courseName"));
        colBadgeID.setCellValueFactory(new PropertyValueFactory<>("badgeID"));
        colBadgeNo.setCellValueFactory(new PropertyValueFactory<>("badgeNo"));
        try {
            resetPage();
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, e.getMessage(), ButtonType.OK).show();
        }
        cbCourseID.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            setCourseNameFromCourseID(newValue);
            try {
                txtBadgeNo.setText(badgeBO.loadBadgeNumberByCourseID(newValue));
            } catch (SQLException | ClassNotFoundException e) {
                throw new RuntimeException(e);
            }
        });
    }

    private void resetPage() throws SQLException, ClassNotFoundException {
        btnDelete.setDisable(true);
        btnUpdate.setDisable(true);
        btnSave.setDisable(false);
        cbCourseID.setValue(null);
        lblCourseName.setText("");
        txtBadgeID.setText(badgeBO.loadNextID());
        txtBadgeNo.setText("");
        loadCourseIDs();
        loadTableData();
    }
    private void loadTableData() throws SQLException, ClassNotFoundException {
          tblBadges.setItems(FXCollections.observableList(
                  badgeBO.loadBadge().stream().map(badgeDTO ->
                          new BadgeTM(
                                  badgeDTO.getCourseID(),
                                  badgeDTO.getCourseName(),
                                  badgeDTO.getBadgeID(),
                                  badgeDTO.getBadgeNo()

                          )).toList()));
      }
      private void loadCourseIDs() throws SQLException, ClassNotFoundException {
          cbCourseID.getItems().clear();
          for (var dto : courseBO.getCourseList()) {
              cbCourseID.getItems().add(dto.getCourseID());
          }
      }
    private void setCourseNameFromCourseID(String courseID) {
        try {
            var dto = courseBO.searchCourse(courseID);
            if (dto != null) {
                lblCourseName.setText(dto.getCourseName());
            } else {
                lblCourseName.setText("N/A");
            }
        } catch (Exception e) {
            e.printStackTrace();
            lblCourseName.setText("Error");
        }
    }
}
