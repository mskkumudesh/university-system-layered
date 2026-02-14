package lk.ijse.education.bo.custom.impl;

import lk.ijse.education.bo.custom.CourseBO;
import lk.ijse.education.bo.exception.DuplicateException;
import lk.ijse.education.bo.exception.NotFoundException;
import lk.ijse.education.bo.util.EntityDTOConverter;
import lk.ijse.education.dao.DAOFactory;
import lk.ijse.education.dao.DAOTYPES;
import lk.ijse.education.dao.custom.CourseDAO;
import lk.ijse.education.dto.CourseDTO;
import lk.ijse.education.entity.Course;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CourseBOImpl implements CourseBO {
    private final CourseDAO courseDAO = DAOFactory.getInstance().getDAO(DAOTYPES.COURSE);
    private final EntityDTOConverter converter = new EntityDTOConverter();
    @Override
    public List<CourseDTO> getCourseList() throws SQLException, ClassNotFoundException {
        List<Course> courses = courseDAO.getAll();
        List<CourseDTO> courseDTOS = new ArrayList<>();
        for (Course course : courses) {
            courseDTOS.add(converter.getCourseDTO(course));
        }
        return courseDTOS;
    }

    @Override
    public void saveCourse(CourseDTO dto) throws SQLException, ClassNotFoundException {
        Optional<Course> s1 = courseDAO.findById(dto.getCourseID());
        if (s1.isPresent()) {
            throw new DuplicateException("Course ID already exists");
        }
        courseDAO.save(converter.getCourse(dto));
    }

    @Override
    public void updateCourse(CourseDTO dto) throws SQLException, ClassNotFoundException {
        Optional<Course> s1 = courseDAO.findById(dto.getCourseID());
        if (s1.isPresent()) {
            if (dto.getCourseID() != s1.get().getCourseID()) {
                throw new DuplicateException("Course ID already exists");
            }
        }
        courseDAO.update(converter.getCourse(dto));

    }

    @Override
    public void deleteCourse(String id) throws SQLException, ClassNotFoundException {
        Optional<Course> s1 = courseDAO.findById(id);
        if (s1.isEmpty()) {
            throw new NotFoundException("Course not found");
        }
        courseDAO.delete(id);
    }

    @Override
    public String loadNextID() throws SQLException, ClassNotFoundException {
        String lastID = courseDAO.getLastId();
        char tableChar = 'C';
        if (lastID != null) {
            String lastNumberingString = lastID.substring(1) ;
            int lastIDNumber = Integer.parseInt(lastNumberingString);
            int nextIdNumber = lastIDNumber + 1;
            return String.format(tableChar + "%03d", nextIdNumber);
        }
        return tableChar + "001";
    }

    @Override
    public CourseDTO searchCourse(String courseID) throws SQLException, ClassNotFoundException {
        Optional<Course> s1 = courseDAO.findById(courseID);
        if (s1.isEmpty()) {
            throw new NotFoundException("Course not found");
        }
        return converter.getCourseDTO(s1.get());
    }

    @Override
    public List<CourseDTO> loadCoursesByDepartID(String departID) throws SQLException, ClassNotFoundException {
        List<Course> courses = courseDAO.coursesByDepartID(departID);
        List<CourseDTO> courseDTOS = new ArrayList<>();
        for (Course course : courses) {
            courseDTOS.add(converter.getCourseDTO(course));
        }
        return courseDTOS;
    }

    @Override
    public String getCourseName(String courseID) throws SQLException, ClassNotFoundException {
        String courseName = courseDAO.getCourseName(courseID);
        if(courseName != null){
            return courseName;
        }
        return "N/A";
    }

    @Override
    public String getCourseID(String badgeID) throws SQLException, ClassNotFoundException {
        String courseID = courseDAO.getCourseID(badgeID);
        if(courseID != null){
            return courseID;
        }
        return "N/A";
    }
}
