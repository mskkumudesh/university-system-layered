package lk.ijse.education.bo.custom.impl;

import lk.ijse.education.bo.BOFactory;
import lk.ijse.education.bo.BOTypes;
import lk.ijse.education.bo.custom.EnrollmentBO;
import lk.ijse.education.bo.exception.DuplicateException;
import lk.ijse.education.bo.exception.NotFoundException;
import lk.ijse.education.bo.util.EntityDTOConverter;
import lk.ijse.education.dao.DAOFactory;
import lk.ijse.education.dao.DAOTYPES;
import lk.ijse.education.dao.custom.EnrollmentDAO;
import lk.ijse.education.dto.EnrollmentDTO;
import lk.ijse.education.entity.Enrollment;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class EnrollmentBOImpl implements EnrollmentBO {
    private final EnrollmentDAO enrollmentDAO = DAOFactory.getInstance().getDAO(DAOTYPES.ENROLLMENT);
    private final EntityDTOConverter converter = new EntityDTOConverter();
    @Override
    public List<EnrollmentDTO> getAllEnrollments() throws SQLException, ClassNotFoundException {
        List<Enrollment> enrollments = enrollmentDAO.getAll();
        List<EnrollmentDTO> enrollmentDTOS = new ArrayList<>();
        for (Enrollment enrollment : enrollments) {
            enrollmentDTOS.add(converter.getEnrollmentDTO(enrollment));

        }
        return enrollmentDTOS;
    }

    @Override
    public void saveEnrollment(EnrollmentDTO dto) throws SQLException, ClassNotFoundException {
        Optional<Enrollment> s1 =enrollmentDAO.isEnrolled(dto.getStudID(),dto.getBadgeID());
        if(s1.isPresent()){
            throw new DuplicateException("Student already enrolled for selected badge");
        }
    }

    @Override
    public void updateEnrollment(EnrollmentDTO dto) throws SQLException, ClassNotFoundException {
        enrollmentDAO.update(converter.getEnrollment(dto));
    }

    @Override
    public void deleteEnrollment(String id) throws SQLException, ClassNotFoundException {
        Optional<Enrollment> s1 =enrollmentDAO.findById(id);
        if(s1.isEmpty()){
            throw new NotFoundException("Enrollment not found");
        }
    }

    @Override
    public String loadNextID() throws SQLException, ClassNotFoundException {
        String lastID = enrollmentDAO.getLastId();
        String tableChar = "EN";
        if (lastID != null) {
            String lastNumberingString = lastID.substring(2) ;
            int lastIDNumber = Integer.parseInt(lastNumberingString);
            int nextIdNumber = lastIDNumber + 1;
            return String.format(tableChar + "%03d", nextIdNumber);
        }
        return tableChar + "001";
    }

    @Override
    public EnrollmentDTO searchEnrollment(String enrollmentID) throws SQLException, ClassNotFoundException {
        Optional<Enrollment> s1 = enrollmentDAO.findById(enrollmentID);
        if(s1.isEmpty()){
            throw new NotFoundException("Enrollment not found");
        }
        return converter.getEnrollmentDTO(s1.get());
    }
}
