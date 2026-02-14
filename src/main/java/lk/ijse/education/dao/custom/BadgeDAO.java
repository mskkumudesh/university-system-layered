package lk.ijse.education.dao.custom;

import lk.ijse.education.dao.CrudDAO;
import lk.ijse.education.dto.BadgeDTO;
import lk.ijse.education.entity.Badge;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface BadgeDAO extends CrudDAO<Badge> {
    Optional<Badge> badgeNumberIsExist(String badgeNumber,String courseID) throws SQLException, ClassNotFoundException;
    List<Badge> loadBadgesByCourseID(String courseID) throws SQLException, ClassNotFoundException;
    String loadNextBadgeNumber(String courseID) throws SQLException, ClassNotFoundException;
}
