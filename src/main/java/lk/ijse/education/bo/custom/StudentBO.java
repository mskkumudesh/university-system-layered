package lk.ijse.education.bo.custom;

import lk.ijse.education.bo.SuperBO;
import lk.ijse.education.dto.StudentDTO;
import lk.ijse.education.entity.Student;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface StudentBO extends SuperBO {
    List<StudentDTO> getAllStudent() throws SQLException, ClassNotFoundException;
    void saveStudent(StudentDTO student) throws SQLException, ClassNotFoundException;
    void updateStudent(StudentDTO student) throws SQLException, ClassNotFoundException;
    void deleteStudent(String studentID) throws SQLException, ClassNotFoundException;
    String loadNextID() throws SQLException, ClassNotFoundException;
    StudentDTO searchStudent(String studentID) throws SQLException, ClassNotFoundException;
    List<StudentDTO> loadStudentsByBadgeID(String badgeID) throws SQLException, ClassNotFoundException;

}
