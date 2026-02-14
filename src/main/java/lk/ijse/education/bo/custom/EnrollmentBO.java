package lk.ijse.education.bo.custom;

import lk.ijse.education.bo.SuperBO;
import lk.ijse.education.dto.EnrollmentDTO;

import java.sql.SQLException;
import java.util.List;

public interface EnrollmentBO extends SuperBO {
    List<EnrollmentDTO> getAllEnrollments() throws SQLException, ClassNotFoundException;
    void saveEnrollment(EnrollmentDTO enrollment) throws SQLException, ClassNotFoundException;
    void updateEnrollment(EnrollmentDTO enrollment) throws SQLException, ClassNotFoundException;
    void deleteEnrollment(String id) throws SQLException, ClassNotFoundException;
    String loadNextID() throws SQLException, ClassNotFoundException;
    EnrollmentDTO searchEnrollment(String enrollmentID) throws SQLException, ClassNotFoundException;
}
