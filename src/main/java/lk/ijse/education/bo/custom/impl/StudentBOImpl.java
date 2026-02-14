package lk.ijse.education.bo.custom.impl;

import javafx.scene.control.Alert;
import lk.ijse.education.bo.custom.StudentBO;
import lk.ijse.education.bo.util.EntityDTOConverter;
import lk.ijse.education.dao.DAOFactory;
import lk.ijse.education.dao.DAOTYPES;
import lk.ijse.education.dao.custom.StudentDAO;
import lk.ijse.education.dto.StudentDTO;
import lk.ijse.education.entity.Student;
import lk.ijse.education.bo.exception.*;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class StudentBOImpl implements StudentBO {
    private final StudentDAO studentDAO = DAOFactory.getInstance().getDAO(DAOTYPES.STUDENT);
    private final EntityDTOConverter converter = new EntityDTOConverter();

    @Override
    public List<StudentDTO> getAllStudent() throws SQLException, ClassNotFoundException {
        List<Student> students = studentDAO.getAll();
        List<StudentDTO> studentDTOs = new ArrayList<>();
        for (Student student : students) {
            studentDTOs.add(converter.getStudentDTO(student));
        }
        return studentDTOs;
    }

    @Override
    public void saveStudent(StudentDTO dto) throws SQLException, ClassNotFoundException {
        Optional<Student> s1 = studentDAO.findById(dto.getStudID());
        if (s1.isPresent()) {
            throw new DuplicateException("student ID already exists");
        }
        Optional<Student> s2 = studentDAO.findByNIC(dto.getNIC());
        if (s2.isPresent()) {
            throw new DuplicateException("NIC already exists");
        }
        Optional<Student> s3 = studentDAO.findByPhone(dto.getTelephone());
        if (s3.isPresent()) {
            throw new DuplicateException("Phone already exists");
        }
        Student student = converter.getStudent(dto);
        boolean save = studentDAO.save(student);
        if (save){
            new Alert(Alert.AlertType.INFORMATION, "Student saved successfully").show();
        }

    }

    @Override
    public void updateStudent(StudentDTO dto) throws SQLException, ClassNotFoundException {
        Optional<Student> studentByIDOptional = studentDAO.findById(dto.getStudID());
        if (studentByIDOptional.isEmpty()) {
            throw new NotFoundException("Student not found");
        }
        Student student1 = studentByIDOptional.get();
        if (student1.getStudID() != dto.getStudID()) {
            throw new DuplicateException("Student ID already exists");
        }
        Optional<Student> studentByNICOptional = studentDAO.findByNIC(dto.getNIC());
        if (studentByNICOptional.isPresent()) {
            Student student = studentByNICOptional.get();
            if (student.getStudID() != dto.getStudID()) {
                throw new DuplicateException("NIC already exists");
            }
            Optional<Student> studentByPhoneOptional = studentDAO.findByPhone(dto.getTelephone());
            if (studentByPhoneOptional.isPresent()) {
                Student student2 = studentByPhoneOptional.get();
                if (student2.getStudID() != dto.getStudID()) {
                    throw new DuplicateException("Phone already exists");
                }
            }
        }
        Student student = converter.getStudent(dto);
        studentDAO.update(student);
    }

    @Override
    public void deleteStudent(String studentID) throws SQLException, ClassNotFoundException {
        Optional<Student> s1 = studentDAO.findById(studentID);
        if (s1.isEmpty()) {
            throw new NotFoundException("student not found");
        }
             studentDAO.delete(studentID);
    }

    @Override
    public String loadNextID() throws SQLException, ClassNotFoundException {
        String lastID =studentDAO.getLastId();
        char tableChar = 'S';
        if (lastID != null) {
            String lastNumberingString = lastID.substring(1) ;
            int lastIDNumber = Integer.parseInt(lastNumberingString);
            int nextIdNumber = lastIDNumber + 1;
            return String.format(tableChar + "%03d", nextIdNumber);
        }
        return tableChar + "001";
    }

    @Override
    public StudentDTO searchStudent(String studentID) throws SQLException, ClassNotFoundException {
        Optional<Student> s1 = studentDAO.findById(studentID);
        if (s1.isEmpty()) {
            throw new NotFoundException("student not found");
        }
        return converter.getStudentDTO(s1.get());
    }

    @Override
    public List<StudentDTO> loadStudentsByBadgeID(String badgeID) throws SQLException, ClassNotFoundException {
        List<Student> students = studentDAO.getStudentsByBadgeID(badgeID);
        List<StudentDTO> studentDTOS = new ArrayList<>();
        for (Student student : students) {
            studentDTOS.add(converter.getStudentDTO(student));
        }
        return studentDTOS;
    }
}
