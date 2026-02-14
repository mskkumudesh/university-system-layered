package lk.ijse.education.dao.custom;

import lk.ijse.education.dao.CrudDAO;
import lk.ijse.education.entity.Course;

import java.sql.SQLException;
import java.util.List;

public interface CourseDAO extends CrudDAO<Course> {
    List<Course> coursesByDepartID(String departID) throws SQLException, ClassNotFoundException;
    String getCourseName(String courseID) throws SQLException, ClassNotFoundException;
    String getCourseID(String badgeID) throws SQLException, ClassNotFoundException;
}
