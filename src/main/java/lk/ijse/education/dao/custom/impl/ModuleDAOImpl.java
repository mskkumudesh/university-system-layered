package lk.ijse.education.dao.custom.impl;

import lk.ijse.education.dao.SQLUtil;
import lk.ijse.education.dao.custom.ModuleDAO;
import lk.ijse.education.dto.ModuleDTO;
import lk.ijse.education.entity.Module;
import lk.ijse.education.util.CrudUtil;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ModuleDAOImpl implements ModuleDAO {
    @Override
    public List<Module> getAll() throws SQLException, ClassNotFoundException {
        List<Module> list = new ArrayList<>();
        ResultSet rst = SQLUtil.execute("select * from student");
        while (rst.next()) {
            list.add(new Module(
                    rst.getString(1),
                    rst.getString(2),
                    rst.getString(3),
                    rst.getString(4),
                    rst.getString(5)
            ));
        }
        return list;
    }

    @Override
    public String getLastId() throws SQLException, ClassNotFoundException {
        ResultSet resultSet = SQLUtil.execute("select moduleID from module order by moduleID desc limit 1");
        if (resultSet.next()) {
            return resultSet.getString(1);
        }
        return null;
    }

    @Override
    public boolean save(Module module) throws SQLException, ClassNotFoundException {
        return SQLUtil.execute("insert into module(moduleID,moduleNo,moduleName,semNo,courseID) values(?,?,?,?,?)",
                module.getModuleID(),
                module.getModuleNo(),
                module.getModuleName(),
                module.getSemNo(),
                module.getCourseID()
        );
    }

    @Override
    public boolean update(Module module) throws SQLException, ClassNotFoundException {
        return SQLUtil.execute("update module set moduleNo = ? , moduleName = ? , semNo = ? , courseID = ? where moduleID = ?",
                module.getModuleNo(),
                module.getModuleName(),
                module.getSemNo(),
                module.getCourseID(),
                module.getModuleID()
        );
    }

    @Override
    public boolean delete(String id) throws SQLException, ClassNotFoundException {
        return SQLUtil.execute("delete from module where moduleID = ?",id);
    }

    @Override
    public List<String> getAllIds() throws SQLException, ClassNotFoundException {
        ResultSet rst = SQLUtil.execute("select moduleID from module");
        List<String> ids = new ArrayList<>();
        while (rst.next()) {
            ids.add(rst.getString(1));
        }
        return ids;
    }

    @Override
    public Optional<Module> findById(String id) throws SQLException, ClassNotFoundException {
        ResultSet rst = SQLUtil.execute("select * from module where moduleID = ?",id);
        if (rst.next()) {
            return Optional.of(new Module(
               rst.getString(1),
               rst.getString(2),
               rst.getString(3),
               rst.getString(4),
               rst.getString(5)
            ));
        }
        return Optional.empty();
    }

    @Override
    public Optional<Module> moduleNoIsExist(String id,String number) throws SQLException, ClassNotFoundException {
        ResultSet rst = SQLUtil.execute("select * from module where courseID = ? , moduleNo = ?",id,number);
        if (rst.next()) {
            return Optional.of(new Module(
                    rst.getString(1),
                    rst.getString(2),
                    rst.getString(3),
                    rst.getString(4),
                    rst.getString(5)
            ));
        }
        return Optional.empty();
    }
    public  List<Module> modulesByCourseID(String courseID) throws SQLException, ClassNotFoundException {
        String sql = "SELECT * FROM module WHERE courseID = ?";
        ResultSet rst = SQLUtil.execute(sql, courseID);

        List<Module> moduleList = new ArrayList<>();

        while (rst.next()) {
            moduleList.add(new Module (
                    rst.getString("moduleID"),
                    rst.getString("moduleNo"),
                    rst.getString("moduleName"),
                    rst.getString("semNo"),
                    rst.getString("courseID")
            ));
        }
        return moduleList;
    }

    public  String getBadgeIDByModule(String moduleID) throws SQLException, ClassNotFoundException {
        String sql = """
                SELECT b.badgeID
                FROM module m
                JOIN course c ON m.courseID = c.courseID
                JOIN badge b ON c.courseID = b.courseID
                WHERE m.moduleID = ?
            """;
        ResultSet rst = SQLUtil.execute(sql, moduleID);

        if (rst.next()) {
            return rst.getString("badgeID");
        }
        return null;
    }
    public  String getBadgeIDByModuleID(String moduleID) throws SQLException, ClassNotFoundException {
        String sql = "SELECT badgeID FROM badge_module WHERE moduleID = ?";
        ResultSet rst = SQLUtil.execute(sql, moduleID);
        if (rst.next()) {
            return rst.getString("badgeID");
        }
        return null;
    }
    public  String getLecturerIDByModuleID(String moduleID) throws SQLException, ClassNotFoundException {
        String sql = "SELECT bml.lecturerID FROM badge_module_lecturer bml " +
                "JOIN badge_module bm ON bml.badge_moduleID = bm.badge_moduleID " +
                "WHERE bm.moduleID = ?";
        ResultSet rst = SQLUtil.execute(sql, moduleID);
        if (rst.next()) {
            return rst.getString("lecturerID");
        }
        return null;
    }
    public  String getCourseNameByModuleID(String moduleID) throws SQLException, ClassNotFoundException {
        String sql = "SELECT c.courseName " +
                "FROM module m " +
                "JOIN course c ON m.courseID = c.courseID " +
                "WHERE m.moduleID = ?";

        ResultSet rst = SQLUtil.execute(sql, moduleID);
        if (rst.next()) {
            return rst.getString("courseName");
        }
        return null;
    }
}
