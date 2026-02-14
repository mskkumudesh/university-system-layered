package lk.ijse.education.dao.custom.impl;

import lk.ijse.education.dao.SQLUtil;
import lk.ijse.education.dao.custom.EmployeeDAO;
import lk.ijse.education.entity.Employees;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class EmployeeDAOImpl implements EmployeeDAO {
    @Override
    public String getLecturerName(String id) throws SQLException, ClassNotFoundException {
        String sql = "SELECT employeeName FROM employees WHERE employeeID = ? AND jobRoll = 'Lecturer'";
        ResultSet rst = SQLUtil.execute(sql,id);
        if (rst.next()) {
            return rst.getString(1);
        }
        return "N/A";
    }

    @Override
    public Optional<Employees> duplicatePhone(String phone) throws SQLException, ClassNotFoundException {
        String sql = "SELECT * FROM employees WHERE telephoneNo = ?";
        ResultSet rst = SQLUtil.execute(sql, phone);
        if (rst.next()) {
            return Optional.of(new Employees(
                    rst.getString(1),
                    rst.getString(2),
                    rst.getString(3),
                    rst.getString(4),
                    rst.getString(5),
                    rst.getDate(6),
                    rst.getString(7),
                    rst.getString(8)
            ));
        }
        return Optional.empty();
    }

    @Override
    public List<Employees> getAll() throws SQLException, ClassNotFoundException {
        ResultSet rst = SQLUtil.execute("SELECT * FROM employees");
        List<Employees> list = new ArrayList<>();
        while (rst.next()) {
            list.add(new Employees(
                    rst.getString(1),
                    rst.getString(2),
                    rst.getString(3),
                    rst.getString(4),
                    rst.getString(5),
                    rst.getDate(6),
                    rst.getString(7),
                    rst.getString(8)
            ));
        }
        return list;
    }

    @Override
    public String getLastId() throws SQLException, ClassNotFoundException {
        ResultSet resultSet= SQLUtil.execute("SELECT employeeID FROM employees ORDER BY employeeID DESC LIMIT 1");
        if (resultSet.next()) {
            return resultSet.getString(1);
        }
        return null;
    }

    @Override
    public boolean save(Employees employees) throws SQLException, ClassNotFoundException {
        return SQLUtil.execute("INSERT INTO employees VALUES(?,?,?,?,?,?,?,?)",
                employees.getEmployeeID(),
                employees.getEmployeeTitle(),
                employees.getEmployeeName(),
                employees.getDepartmentID(),
                employees.getJobRoll(),
                employees.getDOB(),
                employees.getTelephoneNo(),
                employees.getEmployeeAddress());
    }

    @Override
    public boolean update(Employees employees) throws SQLException, ClassNotFoundException {
        return SQLUtil.execute("update employees set employeeTitle = ? , employeeName = ? , departmentID = ? , jobRoll = ? , DOB = ? , telephoneNo = ? , employeeAddress = ? where employeeID = ?",

                employees.getEmployeeTitle(),
                employees.getEmployeeName(),
                employees.getDepartmentID(),
                employees.getJobRoll(),
                employees.getDOB(),
                employees.getTelephoneNo(),
                employees.getEmployeeAddress(),
                employees.getEmployeeID());
    }

    @Override
    public boolean delete(String id) throws SQLException, ClassNotFoundException {
        return SQLUtil.execute("DELETE FROM employees WHERE employeeID = ?",id);
    }

    @Override
    public List<String> getAllIds() throws SQLException, ClassNotFoundException {
        ResultSet resultSet = SQLUtil.execute("SELECT employeeID FROM employees");
        List<String> list = new ArrayList<>();
        while (resultSet.next()) {
            list.add(resultSet.getString(1));
        }
        return list;
    }

    @Override
    public Optional<Employees> findById(String id) throws SQLException, ClassNotFoundException {
        ResultSet resultSet = SQLUtil.execute("SELECT * FROM employees WHERE employeeID = ?",id);
        if (resultSet.next()) {
            return Optional.of(new Employees(
                    resultSet.getString(1),
                    resultSet.getString(2),
                    resultSet.getString(3),
                    resultSet.getString(4),
                    resultSet.getString(5),
                    resultSet.getDate(6),
                    resultSet.getString(7),
                    resultSet.getString(8)
            ));
        }
        return Optional.empty();
    }
}
