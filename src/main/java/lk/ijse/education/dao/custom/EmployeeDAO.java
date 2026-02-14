package lk.ijse.education.dao.custom;

import lk.ijse.education.dao.CrudDAO;
import lk.ijse.education.entity.Employees;

import java.sql.SQLException;
import java.util.Optional;

public interface EmployeeDAO extends CrudDAO<Employees> {
    String getLecturerName(String id) throws SQLException, ClassNotFoundException;
    Optional<Employees> duplicatePhone(String id) throws SQLException, ClassNotFoundException;
}
