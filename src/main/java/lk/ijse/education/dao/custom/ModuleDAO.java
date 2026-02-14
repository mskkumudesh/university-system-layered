package lk.ijse.education.dao.custom;

import lk.ijse.education.dao.CrudDAO;
import lk.ijse.education.entity.Module;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface ModuleDAO extends CrudDAO<Module> {
    Optional<Module> moduleNoIsExist(String id,String number) throws SQLException, ClassNotFoundException;
    List<Module> modulesByCourseID(String courseID) throws SQLException, ClassNotFoundException;
    String getBadgeIDByModule(String moduleID) throws SQLException, ClassNotFoundException;
    String getBadgeIDByModuleID(String moduleID) throws SQLException, ClassNotFoundException;
    String getLecturerIDByModuleID(String moduleID) throws SQLException, ClassNotFoundException;
    String getCourseNameByModuleID(String moduleID) throws SQLException, ClassNotFoundException;
}
