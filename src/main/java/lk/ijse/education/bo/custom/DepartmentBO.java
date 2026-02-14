package lk.ijse.education.bo.custom;

import lk.ijse.education.bo.SuperBO;
import lk.ijse.education.dto.CourseDTO;
import lk.ijse.education.dto.DepartmentDTO;

import java.sql.SQLException;
import java.util.List;

public interface DepartmentBO extends SuperBO {
    List<DepartmentDTO> getAllDepartments() throws SQLException, ClassNotFoundException;
    void saveDepartment(DepartmentDTO department) throws SQLException, ClassNotFoundException;
    void updateDepartment(DepartmentDTO department) throws SQLException, ClassNotFoundException;
    void deleteDepartment(String id) throws SQLException, ClassNotFoundException;
    String loadNextID() throws SQLException, ClassNotFoundException;
    DepartmentDTO searchDepartment(String departmentID) throws SQLException, ClassNotFoundException;
    List<CourseDTO> coursesByDepartID(String departID) throws SQLException, ClassNotFoundException;
    String getDepartName(String departID) throws SQLException, ClassNotFoundException;
    String getDepartID(String departmentID) throws SQLException, ClassNotFoundException;
}
