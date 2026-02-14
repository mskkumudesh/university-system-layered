package lk.ijse.education.bo.custom;

import lk.ijse.education.bo.SuperBO;
import lk.ijse.education.dto.BadgeDTO;

import java.io.Serializable;
import java.sql.SQLException;
import java.util.List;

public interface BadgeBO extends SuperBO {
    List<BadgeDTO> loadBadge() throws SQLException, ClassNotFoundException;
    void saveBadge(BadgeDTO badge) throws SQLException, ClassNotFoundException;
    void updateBadge(BadgeDTO badge) throws SQLException, ClassNotFoundException;
    void deleteBadge(String id) throws SQLException, ClassNotFoundException;
    String loadNextID() throws SQLException, ClassNotFoundException;
    BadgeDTO searchBadge(String badgeID) throws SQLException, ClassNotFoundException;
    List<BadgeDTO> loadBadgeByCourseID(String courseID) throws SQLException, ClassNotFoundException;
    String loadBadgeNumberByCourseID(String courseID) throws SQLException, ClassNotFoundException;
}
