package lk.ijse.education.dao.custom.impl;

import lk.ijse.education.dao.SQLUtil;
import lk.ijse.education.dao.custom.StudentDAO;
import lk.ijse.education.dto.StudentDTO;
import lk.ijse.education.entity.Student;
import lk.ijse.education.util.CrudUtil;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class StudentDAOImpl implements StudentDAO {
    @Override
    public List<Student> getAll() throws SQLException, ClassNotFoundException {
        ResultSet rst  = SQLUtil.execute("select * from student");
        List<Student> list = new ArrayList<>();
        while (rst.next()) {
            list.add(  new Student(
                    rst.getString(1),
                    rst.getString(2),
                    rst.getDate(3),
                    rst.getString(4),
                    rst.getString(5),
                    rst.getString(6)
            ));
        }
        return list;
    }

    @Override
    public String getLastId() throws SQLException, ClassNotFoundException {
    ResultSet resultSet =SQLUtil.execute("select studID from student order by studID desc limit 1");
               if (resultSet.next()) {
                   return resultSet.getString(1);
               }
        return null;
    }

    @Override
    public boolean save(Student student) throws SQLException, ClassNotFoundException {
        return SQLUtil.execute("insert into student(studID,studName,DOB,studAddress,NIC,telephone) values(?,?,?,?,?,?)",
        student.getStudID(),
        student.getStudName(),
        student.getDOB(),
        student.getStudAddress(),
        student.getNIC(),
        student.getTelephone()
        );
    }

    @Override
    public boolean update(Student student) throws SQLException, ClassNotFoundException {
        return SQLUtil.execute("update student set studName = ?, DOB = ?, studAddress = ? , NIC = ? , telephone = ? where studID = ?",
                student.getStudName(),
                student.getDOB(),
                student.getStudAddress(),
                student.getNIC(),
                student.getTelephone(),
                student.getStudID()
        );
    }


    @Override
    public boolean delete(String id) throws SQLException, ClassNotFoundException {
        return SQLUtil.execute("delete from student where studID = ?",id);
    }

    @Override
    public List<String> getAllIds() throws SQLException, ClassNotFoundException {
        ResultSet resultSet = SQLUtil.execute("select studID from student");
        List<String> ids = new ArrayList<>();
        while (resultSet.next()) {
            ids.add(resultSet.getString(1));
        }
        return ids;
    }

    @Override
    public Optional<Student> findById(String id) throws SQLException, ClassNotFoundException {
        ResultSet resultSet = SQLUtil.execute("select * from student where studID = ?",id);
        if (resultSet.next()) {
            return Optional.of(new Student(
                    resultSet.getString(1),
                    resultSet.getString(2),
                    resultSet.getDate(3),
                    resultSet.getString(4),
                    resultSet.getString(5),
                    resultSet.getString(6)
            ));
        }
        return Optional.empty();
    }

    @Override
    public Optional<Student> findByNIC(String nic) throws SQLException, ClassNotFoundException {
        ResultSet rst = SQLUtil.execute("select * from student where NIC = ?",nic);
        if (rst.next()) {
            return Optional.of(new Student(
                    rst.getString(1),
                    rst.getString(2),
                    rst.getDate(3),
                    rst.getString(4),
                    rst.getString(5),
                    rst.getString(6)
            ));
        }
        return Optional.empty();
    }

    @Override
    public Optional<Student> findByPhone(String phone) throws SQLException, ClassNotFoundException {
        ResultSet rst = SQLUtil.execute("select * from student where telephone = ?",phone);
        if (rst.next()) {
            return Optional.of(new Student(
                    rst.getString(1),
                    rst.getString(2),
                    rst.getDate(3),
                    rst.getString(4),
                    rst.getString(5),
                    rst.getString(6)
            ));
        }
        return Optional.empty();
    }
    public List<Student> getStudentsByBadgeID(String badgeID) throws SQLException, ClassNotFoundException {
        ResultSet rst = SQLUtil.execute("SELECT s.*\n" +
                "FROM student s\n" +
                "JOIN enrollment e ON s.studID = e.studID\n" +
                "WHERE e.badgeID = ?;\n", badgeID);
        List<Student> list = new ArrayList<>();
        while (rst.next()) {
            list.add(new Student(
                    rst.getString("studID"),
                    rst.getString("studName"),
                    rst.getDate("DOB"),
                    rst.getString("studAddress"),
                    rst.getString("NIC"),
                    rst.getString("telephone")
            ));
        }
        return list;
    }
}
