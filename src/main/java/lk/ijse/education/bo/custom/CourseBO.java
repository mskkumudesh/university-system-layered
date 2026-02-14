package lk.ijse.education.bo.custom;

import lk.ijse.education.bo.SuperBO;
import lk.ijse.education.dto.CourseDTO;

import java.sql.SQLException;
import java.util.List;

public interface CourseBO extends SuperBO {
    List<CourseDTO> getCourseList() throws SQLException, ClassNotFoundException;
    void saveCourse(CourseDTO course) throws SQLException, ClassNotFoundException;
    void updateCourse(CourseDTO course) throws SQLException, ClassNotFoundException;
    void deleteCourse(String id) throws SQLException, ClassNotFoundException;
    String loadNextID() throws SQLException, ClassNotFoundException;
    CourseDTO searchCourse(String courseID) throws SQLException, ClassNotFoundException;
    List<CourseDTO> loadCoursesByDepartID(String departID) throws SQLException, ClassNotFoundException;
    String getCourseName(String courseID) throws SQLException, ClassNotFoundException;
    String getCourseID(String badgeID) throws SQLException, ClassNotFoundException;

}
