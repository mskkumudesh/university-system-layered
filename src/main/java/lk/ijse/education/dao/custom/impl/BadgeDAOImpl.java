package lk.ijse.education.dao.custom.impl;

import lk.ijse.education.dao.SQLUtil;
import lk.ijse.education.dao.custom.BadgeDAO;
import lk.ijse.education.entity.Badge;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class BadgeDAOImpl implements BadgeDAO {
    @Override
    public List<Badge> getAll() throws SQLException, ClassNotFoundException {
        ResultSet resultSet = SQLUtil.execute("select * from badge");
        List<Badge> list = new ArrayList<>();
        while (resultSet.next()) {
            list.add(new Badge(
                    resultSet.getString(1),
                    resultSet.getString(2),
                    resultSet.getString(3),
                    resultSet.getString(4)
            ));
        }
        return list;
    }

    @Override
    public String getLastId() throws SQLException, ClassNotFoundException {
        ResultSet resultSet = SQLUtil.execute("select badgeID from badge order by badgeID desc limit 1");
        if (resultSet.next()) {
            return resultSet.getString(1);
        }
        return null;
    }

    @Override
    public boolean save(Badge badge) throws SQLException, ClassNotFoundException {
        return SQLUtil.execute("insert into badge(courseID,courseName,badgeID,badgeNo) values(?,?,?,?)",
                badge.getCourseID(),
                badge.getCourseName(),
                badge.getBadgeID(),
                badge.getBadgeNo()
        );
    }

    @Override
    public boolean update(Badge badge) throws SQLException, ClassNotFoundException {
        return SQLUtil.execute("update set courseID = ? , courseName = ? , badgeNo = ? where badgeID = ?",
                badge.getCourseID(),
                badge.getCourseName(),
                badge.getBadgeNo(),
                badge.getBadgeID()
        );
    }

    @Override
    public boolean delete(String id) throws SQLException, ClassNotFoundException {
        return SQLUtil.execute("delete from badge where badgeID = ?", id);
    }

    @Override
    public List<String> getAllIds() throws SQLException, ClassNotFoundException {
        ResultSet resultSet = SQLUtil.execute("select badgeID from student");
        List<String> ids = new ArrayList<>();
        while (resultSet.next()) {
            ids.add(resultSet.getString(1));
        }
        return ids;
    }

    @Override
    public Optional<Badge> findById(String id) throws SQLException, ClassNotFoundException {
        ResultSet resultSet  = SQLUtil.execute("select * from badge where badgeID = ?", id);
        if (resultSet.next()) {
            return Optional.of(new Badge(
                    resultSet.getString(1),
                    resultSet.getString(2),
                    resultSet.getString(3),
                    resultSet.getString(4)
            ));
        }
        return Optional.empty();
    }

    @Override
    public Optional<Badge> badgeNumberIsExist(String badgeNumber, String courseID) throws SQLException, ClassNotFoundException {
        ResultSet resultSet = SQLUtil.execute("select * from badge where badgeNo = ? and courseID = ? ", badgeNumber, courseID);
        if (resultSet.next()) {
            return Optional.of(new Badge(
                    resultSet.getString(1),
                    resultSet.getString(2),
                    resultSet.getString(3),
                    resultSet.getString(4)
            ));
        }
        return Optional.empty();
    }
    public  List<Badge> loadBadgesByCourseID(String courseID) throws SQLException, ClassNotFoundException {
        ResultSet rst = SQLUtil.execute("SELECT * FROM badge WHERE courseID = ?", courseID);
        List<Badge> badgeList = new ArrayList<>();

        while (rst.next()) {
            badgeList.add(new Badge(
                    rst.getString("courseID"),
                    rst.getString("courseName"),
                    rst.getString("badgeID"),
                    rst.getString("badgeNo")
            ));
        }
        return badgeList;
    }

    @Override
    public String loadNextBadgeNumber(String courseID) throws SQLException, ClassNotFoundException {
        ResultSet resultSet = SQLUtil.execute("select badgeNo from badge where courseID = ? order by badgeNo desc limit 1", courseID);
        if (resultSet.next()) {
            return resultSet.getString(1);
        }
        return null;
    }
}
