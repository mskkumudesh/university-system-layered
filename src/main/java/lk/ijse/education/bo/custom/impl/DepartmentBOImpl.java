package lk.ijse.education.bo.custom.impl;

import lk.ijse.education.bo.BOFactory;
import lk.ijse.education.bo.BOTypes;
import lk.ijse.education.bo.custom.DepartmentBO;
import lk.ijse.education.bo.util.EntityDTOConverter;
import lk.ijse.education.dao.DAOFactory;
import lk.ijse.education.dao.DAOTYPES;
import lk.ijse.education.dao.custom.CourseDAO;
import lk.ijse.education.dao.custom.DepartmentDAO;
import lk.ijse.education.dto.CourseDTO;
import lk.ijse.education.dto.DepartmentDTO;
import lk.ijse.education.entity.Course;
import lk.ijse.education.entity.Department;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DepartmentBOImpl implements DepartmentBO {
    private final DepartmentDAO departmentDAO = DAOFactory.getInstance().getDAO(DAOTYPES.DEPARTMENT);
    private final CourseDAO courseDAO = DAOFactory.getInstance().getDAO(DAOTYPES.COURSE);
    private final EntityDTOConverter converter = new EntityDTOConverter();
    @Override
    public List<DepartmentDTO> getAllDepartments() throws SQLException, ClassNotFoundException {
        List<Department> departments = departmentDAO.getAll();
        List<DepartmentDTO> departmentDTOs = new ArrayList<>();
        for (Department department : departments) {
            departmentDTOs.add(converter.getDepartmentDTO(department));
        }
        return departmentDTOs;
    }

    @Override
    public void saveDepartment(DepartmentDTO department) throws SQLException, ClassNotFoundException {

    }

    @Override
    public void updateDepartment(DepartmentDTO department) throws SQLException, ClassNotFoundException {

    }

    @Override
    public void deleteDepartment(String id) throws SQLException, ClassNotFoundException {

    }

    @Override
    public String loadNextID() throws SQLException, ClassNotFoundException {
        return "";
    }

    @Override
    public DepartmentDTO searchDepartment(String departmentID) throws SQLException, ClassNotFoundException {
        return null;
    }

    @Override
    public List<CourseDTO> coursesByDepartID(String departID) throws SQLException, ClassNotFoundException {
        List<Course> courses = courseDAO.coursesByDepartID(departID);
        List<CourseDTO> courseDTOs = new ArrayList<>();
        for (Course course : courses) {
            courseDTOs.add(converter.getCourseDTO(course));
        }
        return courseDTOs;
    }

    @Override
    public String getDepartName(String departID) throws SQLException, ClassNotFoundException {
        String departName = departmentDAO.getDepartmentName(departID);
        if (departName != null) {
            return departName;
        }
        return "N/A";
    }

    @Override
    public String getDepartID(String departmentID) throws SQLException, ClassNotFoundException {
        String departID = departmentDAO.getDepartmentID(departmentID);
        if (departID != null) {
            return departID;
        }
        return "N/A";
    }
}
