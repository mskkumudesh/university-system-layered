package lk.ijse.education.dao.custom;

import lk.ijse.education.dao.CrudDAO;
import lk.ijse.education.entity.Department;

import java.sql.SQLException;

public interface DepartmentDAO extends CrudDAO<Department> {
    String getDepartmentName(String id) throws SQLException, ClassNotFoundException;
    String getDepartmentID(String name) throws SQLException, ClassNotFoundException;
}
