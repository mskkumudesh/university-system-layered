package lk.ijse.education.dao.custom;

import lk.ijse.education.dao.CrudDAO;
import lk.ijse.education.entity.Enrollment;

import java.sql.SQLException;
import java.util.Optional;

public interface EnrollmentDAO extends CrudDAO<Enrollment> {
    Optional<Enrollment> isEnrolled(String studID,String badgeID) throws SQLException, ClassNotFoundException;
}
