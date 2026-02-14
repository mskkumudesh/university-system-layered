package lk.ijse.education.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import lk.ijse.education.bo.BOFactory;
import lk.ijse.education.bo.BOTypes;
import lk.ijse.education.bo.custom.BadgeBO;
import lk.ijse.education.bo.custom.CourseBO;
import lk.ijse.education.bo.custom.DepartmentBO;
import lk.ijse.education.dto.BadgeDTO;
import lk.ijse.education.dto.CourseDTO;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

public class LoadCoursesController {
    private final CourseBO courseBO = BOFactory.getInstance().getBO(BOTypes.COURSE);
    private final BadgeBO badgeBO = BOFactory.getInstance().getBO(BOTypes.BADGE);
    private final DepartmentBO departmentBO = BOFactory.getInstance().getBO(BOTypes.DEPARTMENT);

    @FXML
    private AnchorPane courseAnchorPane;
    @FXML
    private VBox courseContainer;
    @FXML
    private Label lbl;

    public void setCourses(List<CourseDTO> courses) throws SQLException, ClassNotFoundException {
        courseContainer.getChildren().clear();


        for (CourseDTO course : courses) {
            lbl.setText(departmentBO.getDepartName(course.getDepartID())+" Department");
            Button button = new Button(course.getCourseName());
            button.setPrefWidth(200);
            button.setPrefHeight(60);
            button.setAlignment(Pos.CENTER);
            button.setStyle("""
                -fx-background-color: #2196F3;
                -fx-text-fill: white;
                -fx-font-weight: bold;
                -fx-cursor: hand;
            """);
            button.setOnAction(e -> {
                try {
                    loadBadgesByCourse(course.getCourseID());
                } catch (IOException ex) {
                    throw new RuntimeException(ex);
                }
            });
            courseContainer.getChildren().add(button);
        }
    }
    private void loadBadgesByCourse(String courseID) throws IOException {
        try {
            List<BadgeDTO> badges = badgeBO.loadBadgeByCourseID(courseID);
            loadDataAsButtons(badges);
            lbl.setText(courseBO.getCourseName(courseID)+" Course");

        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    private void loadDataAsButtons(List<BadgeDTO> badges) throws IOException, SQLException, ClassNotFoundException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/LoadBadges.fxml"));
        AnchorPane pane = loader.load();
        LoadBadgesController controller = loader.getController();
        controller.setBadge(badges);
        courseAnchorPane.getChildren().clear();


//        AnchorPane.setTopAnchor(pane, 0.0);
//        AnchorPane.setBottomAnchor(pane, 0.0);
//        AnchorPane.setLeftAnchor(pane, 0.0);
//        AnchorPane.setRightAnchor(pane, 0.0);
        pane.prefWidthProperty().bind(courseAnchorPane.widthProperty());
        pane.prefHeightProperty().bind(courseAnchorPane.heightProperty());

        courseAnchorPane.getChildren().add(pane);
    }
}
