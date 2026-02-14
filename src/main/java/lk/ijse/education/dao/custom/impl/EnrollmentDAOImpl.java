package lk.ijse.education.dao.custom.impl;

import lk.ijse.education.dao.SQLUtil;
import lk.ijse.education.dao.custom.EnrollmentDAO;
import lk.ijse.education.entity.Enrollment;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class EnrollmentDAOImpl implements EnrollmentDAO {
    @Override
    public List<Enrollment> getAll() throws SQLException, ClassNotFoundException {
        ResultSet resultSet = SQLUtil.execute("select * from enrollment");
        List<Enrollment> list = new ArrayList<>();
        while (resultSet.next()) {
            list.add(new Enrollment(
                 resultSet.getString(1),
                 resultSet.getString(2),
                 resultSet.getString(3),
                 resultSet.getString(4),
                 resultSet.getString(5),
                 resultSet.getDate(6)
            ));
        }
        return list;
    }

    @Override
    public String getLastId() throws SQLException, ClassNotFoundException {
        ResultSet resultSet = SQLUtil.execute("select enrollmentID from enrollment order by enrollmentID desc limit 1");
        if (resultSet.next()) {
            return resultSet.getString(1);
        }
        return null;
    }

    @Override
    public boolean save(Enrollment enrollment) throws SQLException, ClassNotFoundException {
        return SQLUtil.execute("insert into enrollment(enrollmentID,courseID,courseName,badgeID,studID,regiDate) values(?,?,?,?,?,?)",
                enrollment.getEnrollmentID(),
                enrollment.getCourseID(),
                enrollment.getCourseName(),
                enrollment.getBadgeID(),
                enrollment.getStudID(),
                enrollment.getRegiDate()
        );
    }

    @Override
    public boolean update(Enrollment enrollment) throws SQLException, ClassNotFoundException {
        return SQLUtil.execute("update enrollment set courseID = ? , courseName = ? , badgeID = ? , studID = ? , regiDate = ? where enrollmentID = ?",
                enrollment.getEnrollmentID(),
                enrollment.getCourseID(),
                enrollment.getCourseName(),
                enrollment.getBadgeID(),
                enrollment.getStudID(),
                enrollment.getRegiDate()
        );
    }

    @Override
    public boolean delete(String id) throws SQLException, ClassNotFoundException {
        return SQLUtil.execute("delete from enrollment where enrollmentID = ?",id);
    }

    @Override
    public List<String> getAllIds() throws SQLException, ClassNotFoundException {
        ResultSet resultSet =SQLUtil.execute("select enrollmentID from enrollment");
        List<String> ids = new ArrayList<>();
        while (resultSet.next()) {
            ids.add(resultSet.getString(1));
        }
        return ids;
    }

    @Override
    public Optional<Enrollment> findById(String id) throws SQLException, ClassNotFoundException {
        ResultSet resultSet = SQLUtil.execute("select * from enrollment where enrollmentID = ?");
        if (resultSet.next()) {
            return Optional.of(new Enrollment(
                    resultSet.getString(1),
                    resultSet.getString(2),
                    resultSet.getString(3),
                    resultSet.getString(4),
                    resultSet.getString(5),
                    resultSet.getDate(6)
            ));
        }
        return Optional.empty();
    }

    @Override
    public Optional<Enrollment> isEnrolled(String studID, String badgeID) throws SQLException, ClassNotFoundException {
        ResultSet resultSet = SQLUtil.execute("select * from enrollment where studID = ? and badgeID = ?",studID,badgeID);
        if (resultSet.next()) {
            return Optional.of(new Enrollment(
                    resultSet.getString(1),
                    resultSet.getString(2),
                    resultSet.getString(3),
                    resultSet.getString(4),
                    resultSet.getString(5),
                    resultSet.getDate(6)
            ));
        }
        return Optional.empty();
    }
}
