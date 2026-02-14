package lk.ijse.education.dao.custom.impl;

import lk.ijse.education.dao.SQLUtil;
import lk.ijse.education.dao.custom.SalaryDAO;
import lk.ijse.education.entity.Salary;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class SalaryDAOImpl implements SalaryDAO {
    @Override
    public Optional<Salary> findByEmployeeID(String id) throws SQLException, ClassNotFoundException {
        ResultSet resultSet = SQLUtil.execute("select * from salary where employeeID=?", id);
        if (resultSet.next()) {
            return Optional.of(new Salary(
                    resultSet.getString(1),
                    resultSet.getString(2),
                    resultSet.getDouble(3),
                    resultSet.getString(4),
                    resultSet.getString(5),
                    resultSet.getString(6)
            ));
        }
        return Optional.empty();
    }


    @Override
    public boolean isPayed(String id, String month) throws SQLException, ClassNotFoundException {
        ResultSet resultSet = SQLUtil.execute("select * from salary where employeeID = ? and month = ?", id, month);
        return resultSet.next();
    }

    @Override
    public List<Salary> getAll() throws SQLException, ClassNotFoundException {
        ResultSet resultSet = SQLUtil.execute("select * from salary");
        List<Salary> list = new ArrayList<>();
while (resultSet.next()) {
    Salary salary = new Salary(
            resultSet.getString(1),
            resultSet.getString(2),
            resultSet.getDouble(3),
            resultSet.getString(4),
            resultSet.getString(5),
            resultSet.getString(6)
    );
    list.add(salary);
}
        return list;
    }

    @Override
    public String getLastId() throws SQLException, ClassNotFoundException {
        ResultSet resultSet = SQLUtil.execute("select salaryID from salary order by salaryID desc limit 1");
        if (resultSet.next()) {
            return resultSet.getString(1);
        }
        return null;
    }

    @Override
    public boolean save(Salary salary) throws SQLException, ClassNotFoundException {
        return SQLUtil.execute("insert into salary(salaryID,employeeID,amount,date,month,payMethod) values(?,?,?,?,?,?)",
              salary.getSalaryID(),
              salary.getEmployeeID(),
              salary.getAmount(),
              salary.getDate(),
              salary.getMonth(),
              salary.getPayMethod()
                      );

    }

    @Override
    public boolean update(Salary salary) throws SQLException, ClassNotFoundException {
        return SQLUtil.execute("update salary set salaryID = ?,employeeID = ?,amount = ?,date = ?,month = ?,payMethod = ?",
                salary.getSalaryID(),
                salary.getEmployeeID(),
                salary.getAmount(),
                salary.getDate(),
                salary.getMonth(),
                salary.getPayMethod()
        );
    }

    @Override
    public boolean delete(String id) throws SQLException, ClassNotFoundException {
        return SQLUtil.execute("delete from salary where salaryID = ?", id);
    }

    @Override
    public List<String> getAllIds() throws SQLException, ClassNotFoundException {
        ResultSet resultSet = SQLUtil.execute("select salaryID from salary");
        List<String> list = new ArrayList<>();
        while (resultSet.next()) {
            list.add(resultSet.getString(1));
        }
        return list;
    }

    @Override
    public Optional<Salary> findById(String id) throws SQLException, ClassNotFoundException {
        ResultSet resultSet = SQLUtil.execute("select * from salary where salaryID = ?");
        if (resultSet.next()) {
            return Optional.of(new Salary(
                    resultSet.getString(1),
                    resultSet.getString(2),
                    resultSet.getDouble(3),
                    resultSet.getString(4),
                    resultSet.getString(5),
                    resultSet.getString(6)
            ));
        }
        return Optional.empty();
    }
}
