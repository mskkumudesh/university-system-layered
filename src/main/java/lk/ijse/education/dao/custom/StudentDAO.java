package lk.ijse.education.dao.custom;

import lk.ijse.education.dao.CrudDAO;
import lk.ijse.education.dto.StudentDTO;
import lk.ijse.education.entity.Student;

import java.util.List;
import java.util.Optional;
import java.sql.SQLException;

public interface StudentDAO extends CrudDAO<Student> {
    Optional<Student> findByNIC(String nic) throws SQLException, ClassNotFoundException;

    Optional<Student> findByPhone(String phone) throws SQLException, ClassNotFoundException;
    List<Student> getStudentsByBadgeID(String phone) throws SQLException, ClassNotFoundException;
}
