package lk.ijse.education.bo.custom.impl;

import javafx.scene.control.Alert;
import lk.ijse.education.bo.custom.SalaryBO;
import lk.ijse.education.bo.exception.DuplicateException;
import lk.ijse.education.bo.exception.NotFoundException;
import lk.ijse.education.bo.util.EntityDTOConverter;
import lk.ijse.education.dao.DAOFactory;
import lk.ijse.education.dao.DAOTYPES;
import lk.ijse.education.dao.SQLUtil;
import lk.ijse.education.dao.custom.SalaryDAO;
import lk.ijse.education.dto.SalaryDTO;
import lk.ijse.education.entity.Salary;
import lk.ijse.education.util.CrudUtil;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class SalaryBOImpl implements SalaryBO {
    private final SalaryDAO salaryDAO = DAOFactory.getInstance().getDAO(DAOTYPES.SALARY);
    private final EntityDTOConverter converter = new EntityDTOConverter();
    @Override
    public List<SalaryDTO> getAllSalary() throws SQLException, ClassNotFoundException {
        List<Salary> salaries = salaryDAO.getAll();
        List<SalaryDTO> salaryDTOs = new ArrayList<>();
        for (Salary salary : salaries) {
            salaryDTOs.add(converter.getSalaryDTO(salary));
        }
        return salaryDTOs;
    }

    @Override
    public void saveSalary(SalaryDTO dto) throws SQLException, ClassNotFoundException {
        boolean isPayed = salaryDAO.isPayed(dto.getSalaryID(),dto.getMonth());
        if (isPayed) {
            throw new DuplicateException("Salary already payed for this month for selected employee" );
        }
        Salary salary =converter.getSalary(dto);
        boolean save = salaryDAO.save(salary);
//        if (save) {
//            new Alert(Alert.AlertType.INFORMATION, "Salary paid successfully").show();
//        }else{
//                new Alert(Alert.AlertType.INFORMATION, "failed to paid salary").show();
//            }
    }

    @Override
    public void updateSalary(SalaryDTO dto) throws SQLException, ClassNotFoundException {
        Salary salary = converter.getSalary(dto);
        salaryDAO.update(salary);
    }

    @Override
    public void deleteSalary(String id) throws SQLException, ClassNotFoundException {
        Optional<Salary> salary = salaryDAO.findById(id);
        if (salary.isEmpty()) {
            throw new NotFoundException("salary not found");
        }
        salaryDAO.delete(id);
    }

    @Override
    public String loadNextID() throws SQLException, ClassNotFoundException {
        String lastID =salaryDAO.getLastId();
        String tableChar = "SAL";
        if (lastID != null) {
            String lastNumberinString = lastID.substring(3) ;
            int lastIDNumber = Integer.parseInt(lastNumberinString);
            int nextIdNumber = lastIDNumber + 1;
            return String.format(tableChar + "%02d", nextIdNumber);
        }
        return tableChar + "001";
    }

    @Override
    public SalaryDTO searchSalary(String salaryID) throws SQLException, ClassNotFoundException {
        Optional<Salary> s1 = salaryDAO.findById(salaryID);
        if (s1.isEmpty()) {
            throw new NotFoundException("salary not found");
        }
        return converter.getSalaryDTO(s1.get());
    }
    public  SalaryDTO getLastPaidFromEmployeeID(String employeeID) throws SQLException, ClassNotFoundException {
        String sql = "SELECT * FROM salary WHERE employeeID = ? ORDER BY salaryID DESC LIMIT 1";
        ResultSet rst = SQLUtil.execute(sql, employeeID);
        if (rst.next()) {
            return new SalaryDTO(
                    rst.getString("salaryID"),
                    rst.getString("employeeID"),
                    rst.getDouble("amount"),
                    rst.getString("date"),
                    rst.getString("month"),
                    rst.getString("payMethod")
            );
        }
        return null;
    }
}
