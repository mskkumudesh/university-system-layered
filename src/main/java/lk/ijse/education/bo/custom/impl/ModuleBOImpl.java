package lk.ijse.education.bo.custom.impl;

import javafx.scene.control.Alert;
import lk.ijse.education.bo.custom.ModuleBO;
import lk.ijse.education.bo.exception.DuplicateException;
import lk.ijse.education.bo.exception.NotFoundException;
import lk.ijse.education.bo.util.EntityDTOConverter;
import lk.ijse.education.dao.DAOFactory;
import lk.ijse.education.dao.DAOTYPES;
import lk.ijse.education.dao.custom.ModuleDAO;
import lk.ijse.education.dto.ModuleDTO;
import lk.ijse.education.entity.Module;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ModuleBOImpl implements ModuleBO {
    private final ModuleDAO moduleDAO = DAOFactory.getInstance().getDAO(DAOTYPES.MODULE);
    private final EntityDTOConverter converter = new EntityDTOConverter();
    @Override
    public List<ModuleDTO> getAllModules() throws SQLException, ClassNotFoundException {
        List<Module> modules = moduleDAO.getAll();
        List<ModuleDTO> moduleDTOs = new ArrayList<>();
        for (Module module : modules) {
            moduleDTOs.add(converter.getModuleDTO(module));
        }
        return moduleDTOs;
    }

    @Override
    public void saveModule(ModuleDTO dto) throws SQLException, ClassNotFoundException {
        Optional<Module> s1 = moduleDAO.findById(dto.getModuleID());
        if(s1.isPresent()) {
            throw new DuplicateException("Module ID already exists");
        }
        boolean save =moduleDAO.save(converter.getModule(dto));
        if(save) {
            new Alert(Alert.AlertType.INFORMATION, "Module Saved successfully").show();
        }
    }

    @Override
    public void updateModule(ModuleDTO dto) throws SQLException, ClassNotFoundException {
        Optional<Module> s1 = moduleDAO.moduleNoIsExist(dto.getCourseID(),dto.getModuleNo());
        if(s1.isPresent()) {
            if (s1.get().getModuleID() != dto.getModuleID()) {
                throw new DuplicateException("Module number already exists for selected course");
            }
        }
        moduleDAO.update(converter.getModule(dto));

    }

    @Override
    public void deleteModule(String id) throws SQLException, ClassNotFoundException {
        moduleDAO.delete(id);
    }

    @Override
    public String loadNextID() throws SQLException, ClassNotFoundException {
        String lastID = moduleDAO.getLastId();
        char tableChar ='M';
        if(lastID != null) {
            String lastNumberingString = lastID.substring(1) ;
            int lastIDNumber = Integer.parseInt(lastNumberingString);
            int nextIdNumber = lastIDNumber + 1;
            return String.format(tableChar + "%03d", nextIdNumber);
        }
        return tableChar + "001";
    }

    @Override
    public ModuleDTO searchModule(String moduleID) throws SQLException, ClassNotFoundException {
        Optional<Module>  s1 = moduleDAO.findById(moduleID);
        if(s1.isEmpty()) {
            throw new NotFoundException("Module not found");
        }
        return converter.getModuleDTO(s1.get());
    }

    @Override
    public List<ModuleDTO> modulesByCourseID(String courseID) throws SQLException, ClassNotFoundException {
        List<Module> modules = moduleDAO.modulesByCourseID(courseID);
        List<ModuleDTO> moduleDTOs = new ArrayList<>();
        for (Module module : modules) {
            moduleDTOs.add(converter.getModuleDTO(module));
        }
        return moduleDTOs;
    }

    @Override
    public String getLecturerIDByModuleID(String moduleID) throws SQLException, ClassNotFoundException {
        String lecturerID = moduleDAO.getLecturerIDByModuleID(moduleID);
        if(lecturerID != null) {
            return lecturerID;
        }
        return "N/A";
    }

    @Override
    public String getCourseNameByModuleID(String moduleID) throws SQLException, ClassNotFoundException {
        String courseName = moduleDAO.getCourseNameByModuleID(moduleID);
        if(courseName != null) {
            return courseName;
        }
        return "N/A";
    }

    @Override
    public String getBadgeIDByModuleID(String moduleID) throws SQLException, ClassNotFoundException {
        String badgeID = moduleDAO.getBadgeIDByModuleID(moduleID);
        if(badgeID != null) {
            return badgeID;
        }
        return "N/A";
    }

    @Override
    public String getBadgeIDByModule(String moduleID) throws SQLException, ClassNotFoundException {
        String badgeID = moduleDAO.getBadgeIDByModule(moduleID);
        if(badgeID != null) {
            return badgeID;
        }
        return "N/A";
    }
}
