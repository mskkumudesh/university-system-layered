package lk.ijse.education.dao.custom;

import lk.ijse.education.dao.CrudDAO;
import lk.ijse.education.entity.Salary;

import java.sql.SQLException;
import java.util.Optional;

public interface SalaryDAO extends CrudDAO<Salary> {
    Optional<Salary> findByEmployeeID(String id) throws SQLException, ClassNotFoundException;
    boolean isPayed(String id, String month) throws SQLException, ClassNotFoundException;
}
