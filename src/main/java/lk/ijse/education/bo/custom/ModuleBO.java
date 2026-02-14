package lk.ijse.education.bo.custom;

import lk.ijse.education.bo.SuperBO;
import lk.ijse.education.dto.ModuleDTO;

import java.sql.SQLException;
import java.util.List;

public interface ModuleBO extends SuperBO {
    List<ModuleDTO> getAllModules() throws SQLException, ClassNotFoundException;
    void saveModule(ModuleDTO module) throws SQLException, ClassNotFoundException;
    void updateModule(ModuleDTO module) throws SQLException, ClassNotFoundException;
    void deleteModule(String id) throws SQLException, ClassNotFoundException;
    String loadNextID() throws SQLException, ClassNotFoundException;
    ModuleDTO searchModule(String moduleID) throws SQLException, ClassNotFoundException;
    List<ModuleDTO> modulesByCourseID(String courseID) throws SQLException, ClassNotFoundException;
    String getLecturerIDByModuleID(String moduleID) throws SQLException, ClassNotFoundException;
    String getCourseNameByModuleID(String moduleID) throws SQLException, ClassNotFoundException;
    String getBadgeIDByModuleID(String moduleID) throws SQLException, ClassNotFoundException;
    String getBadgeIDByModule(String moduleID) throws SQLException, ClassNotFoundException;


}
