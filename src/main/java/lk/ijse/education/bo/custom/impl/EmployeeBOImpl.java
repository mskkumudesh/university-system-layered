package lk.ijse.education.bo.custom.impl;

import lk.ijse.education.bo.custom.EmployeeBO;
import lk.ijse.education.bo.exception.DuplicateException;
import lk.ijse.education.bo.exception.NotFoundException;
import lk.ijse.education.bo.util.EntityDTOConverter;
import lk.ijse.education.dao.DAOFactory;
import lk.ijse.education.dao.DAOTYPES;
import lk.ijse.education.dao.SQLUtil;
import lk.ijse.education.dao.custom.EmployeeDAO;
import lk.ijse.education.dto.EmployeeDTO;
import lk.ijse.education.entity.Employees;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class EmployeeBOImpl implements EmployeeBO {
    private final EmployeeDAO employeeDAO = DAOFactory.getInstance().getDAO(DAOTYPES.EMPLOYEE);
    private final EntityDTOConverter converter = new EntityDTOConverter();
    @Override
    public List<EmployeeDTO> getAllEmployee() throws SQLException, ClassNotFoundException {
        List<Employees> employees = employeeDAO.getAll();
        List<EmployeeDTO> employeeDTOs = new ArrayList<>();
        for (Employees employee : employees) {
            employeeDTOs.add(converter.getEmployeeDTO(employee));
        }
        return employeeDTOs;
    }

    @Override
    public void saveEmployee(EmployeeDTO dto) throws SQLException, ClassNotFoundException {
        Optional<Employees> s1 = employeeDAO.duplicatePhone(dto.getTelephoneNo());
        if (s1.isPresent()) {
            throw new DuplicateException("Employee already exists with given telephone number");
        }
        Employees employee = converter.getEmployees(dto);
        boolean save = employeeDAO.save(employee);
    }

    @Override
    public void updateEmployee(EmployeeDTO dto) throws SQLException, ClassNotFoundException {
        Optional<Employees> s1 = employeeDAO.findById(dto.getEmployeeID());
        if (s1.isEmpty()) {
            throw new NotFoundException("Employee not found");
        }
       Optional<Employees> s2 = employeeDAO.duplicatePhone(dto.getTelephoneNo());
        if (s2.isPresent()) {
            throw new DuplicateException("Employee already exists with given telephone number");
        }
        Employees employee = converter.getEmployees(dto);
        employeeDAO.update(employee);
    }

    @Override
    public void deleteEmployee(String id) throws SQLException, ClassNotFoundException {
        Optional<Employees> s1 = employeeDAO.findById(id);
        if (s1.isEmpty()) {
            throw new NotFoundException("Employee not found");
        }
         employeeDAO.delete(id);
    }

    @Override
    public String loadNextID() throws SQLException, ClassNotFoundException {
        String lastID = employeeDAO.getLastId();
        char tableChar = 'E';
        if (lastID != null) {
            String lastNumberingString = lastID.substring(1) ;
            int lastIDNumber = Integer.parseInt(lastNumberingString);
            int nextIdNumber = lastIDNumber + 1;
            return String.format(tableChar + "%03d", nextIdNumber);
        }
        return tableChar + "001";
    }

    @Override
    public EmployeeDTO searchEmployee(String employeeID) throws SQLException, ClassNotFoundException {
        Optional<Employees> s1 = employeeDAO.findById(employeeID);
        if (s1.isEmpty()) {
        throw new NotFoundException("Employee not found");
        }
        return converter.getEmployeeDTO(s1.get());
    }

    @Override
    public String getLecturerName(String employeeID) throws SQLException, ClassNotFoundException {
        String lecturerName = employeeDAO.getLecturerName(employeeID);
        if (lecturerName != null) {
            return lecturerName;
        }
        return "N/A";
    }
}
