package lk.ijse.education.dao.custom.impl;

import lk.ijse.education.dao.SQLUtil;
import lk.ijse.education.dao.custom.CourseDAO;
import lk.ijse.education.dto.CourseDTO;
import lk.ijse.education.entity.Course;
import lk.ijse.education.util.CrudUtil;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CourseDAOImpl implements CourseDAO {
    @Override
    public List<Course> getAll() throws SQLException, ClassNotFoundException {
        ResultSet resultSet = SQLUtil.execute("select * from course");
        List<Course> list = new ArrayList<>();
        while (resultSet.next()) {
            list.add(new Course(
                  resultSet.getString(1),
                  resultSet.getString(2),
                  resultSet.getString(3),
                  resultSet.getString(4),
                  resultSet.getString(5),
                  resultSet.getDouble(6)
            ));
        }
        return list;
    }

    @Override
    public String getLastId() throws SQLException, ClassNotFoundException {
        ResultSet resultSet = SQLUtil.execute("select courseID from course order by courseID desc limit 1");
        if (resultSet.next()) {
            return resultSet.getString(1);
        }
        return null;
    }

    @Override
    public boolean save(Course course) throws SQLException, ClassNotFoundException {
        return SQLUtil.execute("insert into course(courseID,courseName,duration,numberOfSemesters,departID,fee) values(?,?,?,?,?,?)",
                course.getCourseID(),
                course.getCourseName(),
                course.getDuration(),
                course.getNumberOfSemesters(),
                course.getDepartID(),
                course.getFee()
        );
    }

    @Override
    public boolean update(Course course) throws SQLException, ClassNotFoundException {
        return SQLUtil.execute("update set course courseName = ? , duration = ? , numberOfSemesters = ? , departID = ? , fee = ? where courseID = ? ",
                course.getCourseName(),
                course.getDuration(),
                course.getNumberOfSemesters(),
                course.getDepartID(),
                course.getFee()
        );
    }

    @Override
    public boolean delete(String id) throws SQLException, ClassNotFoundException {
        return SQLUtil.execute("delete from course where studID = ?",id);
    }

    @Override
    public List<String> getAllIds() throws SQLException, ClassNotFoundException {
        ResultSet resultSet = SQLUtil.execute("select courseID from course");
        List<String> ids = new ArrayList<>();
        while (resultSet.next()) {
            ids.add(resultSet.getString(1));
        }
        return ids;
    }

    @Override
    public Optional<Course> findById(String id) throws SQLException, ClassNotFoundException {
        ResultSet resultSet = SQLUtil.execute("select * from course where courseID = ?",id);
        if (resultSet.next()) {
            return Optional.of(new Course(
                    resultSet.getString(1),
                    resultSet.getString(2),
                    resultSet.getString(3),
                    resultSet.getString(4),
                    resultSet.getString(5),
                    resultSet.getDouble(6)
            ));
        }
        return Optional.empty();
    }
    public  List<Course> coursesByDepartID(String departmentId) throws SQLException, ClassNotFoundException {
        ResultSet rst = SQLUtil.execute("SELECT * FROM course WHERE departID = ?", departmentId);

        List<Course> courseList = new ArrayList<>();
        while (rst.next()) {
            courseList.add(new Course(
                    rst.getString("courseID"),
                    rst.getString("courseName"),
                    rst.getString("duration"),
                    rst.getString("numberOfSemesters"),
                    rst.getString("departID"),
                    rst.getDouble("fee")
            ));
        }
        return courseList;
    }

    public  String getCourseName(String courseID) throws SQLException, ClassNotFoundException {
        ResultSet rst = SQLUtil.execute("SELECT courseName FROM course WHERE courseID = ?", courseID);

        if (rst.next()) {
            return rst.getString("courseName");
        }
        return null;
    }
    public  String getCourseID(String badgeID) throws SQLException, ClassNotFoundException {
        ResultSet rst = SQLUtil.execute(
            """
            select c.courseName
            from course c
            join badge b on c.courseID = b.courseID
            where b.badgeID = ?
        """, badgeID);

        if (rst.next()) {
            return rst.getString("courseName");
        }
        return null;
    }
}
