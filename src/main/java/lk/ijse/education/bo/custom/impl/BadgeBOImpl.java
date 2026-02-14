package lk.ijse.education.bo.custom.impl;

import lk.ijse.education.bo.custom.BadgeBO;
import lk.ijse.education.bo.exception.DuplicateException;
import lk.ijse.education.bo.exception.NotFoundException;
import lk.ijse.education.bo.util.EntityDTOConverter;
import lk.ijse.education.dao.DAOFactory;
import lk.ijse.education.dao.DAOTYPES;
import lk.ijse.education.dao.custom.BadgeDAO;
import lk.ijse.education.dto.BadgeDTO;
import lk.ijse.education.entity.Badge;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class BadgeBOImpl implements BadgeBO {
    private final BadgeDAO badgeDAO = DAOFactory.getInstance().getDAO(DAOTYPES.BADGE);
    private final EntityDTOConverter converter = new EntityDTOConverter();
    @Override
    public List<BadgeDTO> loadBadge() throws SQLException, ClassNotFoundException {
        List<Badge> badges = badgeDAO.getAll();
        List<BadgeDTO> badgeDTOS = new ArrayList<>();
        for (Badge badge : badges) {
            badgeDTOS.add(converter.getBadgeDTO(badge));
        }
        return badgeDTOS;
    }

    @Override
    public void saveBadge(BadgeDTO badge) throws SQLException, ClassNotFoundException {
        Optional<Badge> s1 = badgeDAO.findById(badge.getBadgeID());
        if (s1.isPresent()) {
            throw new DuplicateException("Badge ID already exists");
        }
        badgeDAO.save(converter.getBadge(badge));
    }

    @Override
    public void updateBadge(BadgeDTO badge) throws SQLException, ClassNotFoundException {
        Optional<Badge> s1 = badgeDAO.findById(badge.getBadgeID());
        if (s1.isPresent()) {
            if (badge.getBadgeID() != s1.get().getBadgeID()) {
                throw new DuplicateException("Badge ID already exists");
            }
        }
        Optional<Badge> s2 = badgeDAO.badgeNumberIsExist(badge.getBadgeNo(),badge.getCourseID());
        if (s2.isPresent()) {
            throw new DuplicateException("Badge Number already exists for selected course");
        }
        badgeDAO.update(converter.getBadge(badge));
    }

    @Override
    public void deleteBadge(String id) throws SQLException, ClassNotFoundException {
        Optional<Badge> s1 = badgeDAO.findById(id);
        if (s1.isEmpty()) {
            throw new DuplicateException("Badge not found");
        }
        badgeDAO.delete(id);
    }

    @Override
    public String loadNextID() throws SQLException, ClassNotFoundException {
        String lastID = badgeDAO.getLastId();
        char tableChar = 'B';
        if (lastID != null) {
            String lastNumberingString = lastID.substring(1) ;
            int lastIDNumber = Integer.parseInt(lastNumberingString);
            int nextIdNumber = lastIDNumber + 1;
            return String.format(tableChar + "%03d", nextIdNumber);
        }
        return tableChar + "001";
    }

    @Override
    public BadgeDTO searchBadge(String badgeID) throws SQLException, ClassNotFoundException {
        Optional<Badge> s1 = badgeDAO.findById(badgeID);
        if (s1.isEmpty()) {
            throw new NotFoundException("Badge not found");
        }
        return converter.getBadgeDTO(s1.get());
    }

    @Override
    public List<BadgeDTO> loadBadgeByCourseID(String courseID) throws SQLException, ClassNotFoundException {
        List<Badge> badges = badgeDAO.loadBadgesByCourseID(courseID);
        List<BadgeDTO> badgeDTOS = new ArrayList<>();
        for (Badge badge : badges) {
            badgeDTOS.add(converter.getBadgeDTO(badge));
        }
        return badgeDTOS;
    }

    @Override
    public String loadBadgeNumberByCourseID(String courseID) throws SQLException, ClassNotFoundException {
        String badgeNumber = badgeDAO.loadNextBadgeNumber(courseID);
        if (badgeNumber != null) {
            int lastIDNumber = Integer.parseInt(badgeNumber);
            int nextIdNumber = lastIDNumber + 1;
            return String.format( "%03d", nextIdNumber);
        }
        return  "001";
    }
}
