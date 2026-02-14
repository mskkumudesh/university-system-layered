package lk.ijse.education.bo.exception;

import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;

public class DuplicateException extends RuntimeException {
    public DuplicateException(String message) {
        super(message);


        Alert alert = new Alert(AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText("Duplicate Found");
        alert.setContentText(message);
        alert.showAndWait();
    }
}
