package lk.ijse.education.dao.custom.impl;

import lk.ijse.education.dao.SQLUtil;
import lk.ijse.education.dao.custom.DepartmentDAO;
import lk.ijse.education.entity.Department;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class DepartmentDAOImpl implements DepartmentDAO {
    @Override
    public List<Department> getAll() throws SQLException, ClassNotFoundException {
        ResultSet resultSet = SQLUtil.execute("select * from department");
        List<Department> list = new ArrayList<>();
        while (resultSet.next()) {
            list.add(new Department(
                    resultSet.getString(1),
                    resultSet.getString(2),
                    resultSet.getString(3),
                    resultSet.getString(4),
                    resultSet.getString(5)
            ));
        }
        return list;
    }

    @Override
    public String getLastId() throws SQLException, ClassNotFoundException {
        ResultSet resultSet = SQLUtil.execute("select departID from department order by departID desc limit 1");
        if (resultSet.next()) {
            return resultSet.getString(1);
        }
        return null;
    }

    @Override
    public boolean save(Department department) throws SQLException, ClassNotFoundException {
        return SQLUtil.execute("insert into department(departID,departName,headTitle,departHead,telephoneNo) values(?,?,?,?,?)",
                department.getDepartID(),
                department.getDepartName(),
                department.getHeadTitle(),
                department.getDepartHead(),
                department.getTelephoneNo()
        );
    }

    @Override
    public boolean update(Department department) throws SQLException, ClassNotFoundException {
        return SQLUtil.execute("update department set departName = ? , headTitle = ? , departHead = ? , telephoneNo = ? where departID = ?",
                department.getDepartName(),
                department.getHeadTitle(),
                department.getDepartHead(),
                department.getTelephoneNo(),
                department.getDepartID()
        );
    }

    @Override
    public boolean delete(String id) throws SQLException, ClassNotFoundException {
        return SQLUtil.execute("delete from department where departID = ?", id);
    }

    @Override
    public List<String> getAllIds() throws SQLException, ClassNotFoundException {
        ResultSet resultSet = SQLUtil.execute("select departID from department");
        List<String> ids = new ArrayList<>();
        while (resultSet.next()) {
            ids.add(resultSet.getString(1));
        }
        return ids;
    }

    @Override
    public Optional<Department> findById(String id) throws SQLException, ClassNotFoundException {
        ResultSet resultSet = SQLUtil.execute("select * from department where departID = ?", id);
        if (resultSet.next()) {
            return Optional.of(new Department(
                    resultSet.getString(1),
                    resultSet.getString(2),
                    resultSet.getString(3),
                    resultSet.getString(4),
                    resultSet.getString(5)
            ));
        }
        return Optional.empty();
    }

    @Override
    public String getDepartmentName(String id) throws SQLException, ClassNotFoundException {
        ResultSet resultSet = SQLUtil.execute("select departName from department where departID = ?", id);
        if (resultSet.next()) {
            return resultSet.getString(1);
        }
        return null;
    }

    @Override
    public String getDepartmentID(String name) throws SQLException, ClassNotFoundException {
        ResultSet resultSet = SQLUtil.execute("select departID from department where departName = ?", name);
        if (resultSet.next()) {
            return resultSet.getString(1);
        }
        return null;
    }
}
