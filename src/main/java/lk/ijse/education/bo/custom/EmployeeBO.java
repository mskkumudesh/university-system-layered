package lk.ijse.education.bo.custom;

import lk.ijse.education.bo.SuperBO;
import lk.ijse.education.dto.EmployeeDTO;

import java.sql.SQLException;
import java.util.List;

public interface EmployeeBO extends SuperBO {
    List<EmployeeDTO> getAllEmployee() throws SQLException, ClassNotFoundException;
    void saveEmployee(EmployeeDTO employee) throws SQLException, ClassNotFoundException;
    void updateEmployee(EmployeeDTO employee) throws SQLException, ClassNotFoundException;
    void deleteEmployee(String id) throws SQLException, ClassNotFoundException;
    String loadNextID() throws SQLException, ClassNotFoundException;
    EmployeeDTO searchEmployee(String employeeID) throws SQLException, ClassNotFoundException;
    String getLecturerName(String employeeID) throws SQLException, ClassNotFoundException;
}
