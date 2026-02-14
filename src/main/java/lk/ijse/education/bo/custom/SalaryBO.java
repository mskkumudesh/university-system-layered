package lk.ijse.education.bo.custom;

import lk.ijse.education.bo.SuperBO;
import lk.ijse.education.dto.SalaryDTO;
import lk.ijse.education.dto.StudentDTO;

import java.sql.SQLException;
import java.util.List;

public interface SalaryBO extends SuperBO {
    List<SalaryDTO> getAllSalary() throws SQLException, ClassNotFoundException;
    void saveSalary(SalaryDTO salary) throws SQLException, ClassNotFoundException;
    void updateSalary(SalaryDTO salary) throws SQLException, ClassNotFoundException;
    void deleteSalary(String id) throws SQLException, ClassNotFoundException;
    String loadNextID() throws SQLException, ClassNotFoundException;
    SalaryDTO searchSalary(String salaryID) throws SQLException, ClassNotFoundException;
    SalaryDTO getLastPaidFromEmployeeID(String employeeID) throws SQLException, ClassNotFoundException;
}
