package lk.ijse.education.bo.util;

import lk.ijse.education.dto.*;
import lk.ijse.education.entity.*;
import lk.ijse.education.entity.Module;

import java.sql.SQLException;

public class EntityDTOConverter {
    public StudentDTO getStudentDTO(Student student)  {
        StudentDTO studentDTO = new StudentDTO();
        studentDTO.setStudID(student.getStudID());
        studentDTO.setStudName(student.getStudName());
        studentDTO.setDOB(student.getDOB());
        studentDTO.setStudAddress(student.getStudAddress());
        studentDTO.setNIC(student.getNIC());
        studentDTO.setTelephone(student.getTelephone());
        return studentDTO;
    }
    public Student getStudent(StudentDTO studentDTO) throws SQLException{
        Student student = new Student();
        student.setStudID(studentDTO.getStudID());
        student.setStudName(studentDTO.getStudName());
        student.setDOB(studentDTO.getDOB());
        student.setStudAddress(studentDTO.getStudAddress());
        student.setNIC(studentDTO.getNIC());
        student.setTelephone(studentDTO.getTelephone());
        return student;
    }
    public SalaryDTO getSalaryDTO(Salary salary) throws SQLException{
        SalaryDTO salaryDTO = new SalaryDTO();
        salaryDTO.setSalaryID(salary.getSalaryID());
        salaryDTO.setEmployeeID(salary.getEmployeeID());
        salaryDTO.setAmount(salary.getAmount());
        salaryDTO.setDate(salary.getDate());
        salaryDTO.setMonth(salary.getMonth());
        salaryDTO.setPayMethod(salary.getPayMethod());
        return salaryDTO;
    }
    public Salary getSalary(SalaryDTO salaryDTO) throws SQLException{
        Salary salary = new Salary();
        salary.setSalaryID(salaryDTO.getSalaryID());
        salary.setEmployeeID(salaryDTO.getEmployeeID());
        salary.setAmount(salaryDTO.getAmount());
        salary.setDate(salaryDTO.getDate());
        salary.setMonth(salaryDTO.getMonth());
        salary.setPayMethod(salaryDTO.getPayMethod());
        return salary;
    }
    public EmployeeDTO getEmployeeDTO(Employees employee) throws SQLException{
        EmployeeDTO employeeDTO = new EmployeeDTO();
        employeeDTO.setEmployeeID(employee.getEmployeeID());
        employeeDTO.setEmployeeTitle(employee.getEmployeeTitle());
        employeeDTO.setEmployeeName(employee.getEmployeeName());
        employeeDTO.setDepartmentID(employee.getDepartmentID());
        employeeDTO.setJobRoll(employee.getJobRoll());
        employeeDTO.setDOB(employee.getDOB());
        employeeDTO.setTelephoneNo(employee.getTelephoneNo());
        employeeDTO.setEmployeeAddress(employee.getEmployeeAddress());
        return employeeDTO;
    }
    public Employees getEmployees(EmployeeDTO employeeDTO) throws SQLException{
        Employees employees = new Employees();
        employees.setEmployeeID(employeeDTO.getEmployeeID());
        employees.setEmployeeTitle(employeeDTO.getEmployeeTitle());
        employees.setEmployeeName(employeeDTO.getEmployeeName());
        employees.setDepartmentID(employeeDTO.getDepartmentID());
        employees.setJobRoll(employeeDTO.getJobRoll());
        employees.setDOB(employeeDTO.getDOB());
        employees.setTelephoneNo(employeeDTO.getTelephoneNo());
        employees.setEmployeeAddress(employeeDTO.getEmployeeAddress());
        return employees;
    }
    public PaymentDTO getPaymentDTO(Payment payment) throws SQLException{
        PaymentDTO paymentDTO = new PaymentDTO();
        paymentDTO.setPaymentID(payment.getPaymentID());
        paymentDTO.setStudID(payment.getStudID());
        paymentDTO.setCourseID(payment.getCourseID());
        paymentDTO.setSemesterNo(payment.getSemesterNo());
        paymentDTO.setDate(payment.getDate());
        paymentDTO.setAmount(payment.getAmount());
        return paymentDTO;
    }
    public Payment getPayment(PaymentDTO paymentDTO) throws SQLException{
        Payment payment = new Payment();
        payment.setPaymentID(paymentDTO.getPaymentID());
        payment.setStudID(paymentDTO.getStudID());
        payment.setCourseID(paymentDTO.getCourseID());
        payment.setSemesterNo(paymentDTO.getSemesterNo());
        payment.setDate(paymentDTO.getDate());
        payment.setAmount(paymentDTO.getAmount());
        return payment;
    }
    public ModuleDTO getModuleDTO(Module module) throws SQLException{
        ModuleDTO moduleDTO = new ModuleDTO();
        moduleDTO.setModuleID(module.getModuleID());
        moduleDTO.setModuleNo(module.getModuleNo());
        moduleDTO.setModuleName(module.getModuleName());
        moduleDTO.setSemNo(module.getSemNo());
        moduleDTO.setCourseID(module.getCourseID());
        return moduleDTO;
    }
    public Module getModule(ModuleDTO moduleDTO) throws SQLException{
        Module module = new Module();
        module.setModuleID(moduleDTO.getModuleID());
        module.setModuleNo(moduleDTO.getModuleNo());
        module.setModuleName(moduleDTO.getModuleName());
        module.setSemNo(moduleDTO.getSemNo());
        module.setCourseID(moduleDTO.getCourseID());
        return module;
    }
    public EnrollmentDTO getEnrollmentDTO(Enrollment enrollment) throws SQLException{
        EnrollmentDTO enrollmentDTO = new EnrollmentDTO();
       enrollmentDTO.setEnrollmentID(enrollment.getEnrollmentID());
       enrollmentDTO.setCourseID(enrollment.getCourseID());
       enrollmentDTO.setCourseName(enrollment.getCourseName());
       enrollmentDTO.setBadgeID(enrollment.getBadgeID());
       enrollmentDTO.setStudID(enrollment.getStudID());
       enrollmentDTO.setRegiDate(enrollment.getRegiDate());
       return enrollmentDTO;
    }
    public Enrollment getEnrollment(EnrollmentDTO enrollmentDTO) throws SQLException{
        Enrollment enrollment = new Enrollment();
        enrollment.setEnrollmentID(enrollmentDTO.getEnrollmentID());
        enrollment.setCourseID(enrollmentDTO.getCourseID());
        enrollment.setCourseName(enrollmentDTO.getCourseName());
        enrollment.setBadgeID(enrollmentDTO.getBadgeID());
        enrollment.setStudID(enrollmentDTO.getStudID());
        enrollment.setRegiDate(enrollmentDTO.getRegiDate());
        return enrollment;
    }
    public DepartmentDTO getDepartmentDTO(Department department) throws SQLException{
        DepartmentDTO departmentDTO = new DepartmentDTO();
        departmentDTO.setDepartID(department.getDepartID());
        departmentDTO.setDepartName(department.getDepartName());
        departmentDTO.setHeadTitle(department.getHeadTitle());
        departmentDTO.setDepartHead(department.getDepartHead());
        departmentDTO.setTelephoneNo(department.getTelephoneNo());
        return departmentDTO;
    }
    public Department getDepartment(DepartmentDTO departmentDTO) throws SQLException{
        Department department = new Department();
        department.setDepartID(departmentDTO.getDepartID());
        department.setDepartName(departmentDTO.getDepartName());
        department.setHeadTitle(departmentDTO.getHeadTitle());
        department.setDepartHead(departmentDTO.getDepartHead());
        department.setTelephoneNo(departmentDTO.getTelephoneNo());
        return department;
    }
    public CourseDTO getCourseDTO(Course course) throws SQLException{
        CourseDTO courseDTO = new CourseDTO();
        courseDTO.setCourseID(course.getCourseID());
        courseDTO.setCourseName(course.getCourseName());
        courseDTO.setDuration(course.getDuration());
        courseDTO.setNumberOfSemesters(course.getNumberOfSemesters());
        courseDTO.setDepartID(course.getDepartID());
        courseDTO.setFee(course.getFee());
        return courseDTO;
    }
    public Course getCourse(CourseDTO courseDTO) throws SQLException{
        Course course = new Course();
        course.setCourseID(courseDTO.getCourseID());
        course.setCourseName(courseDTO.getCourseName());
        course.setDuration(courseDTO.getDuration());
        course.setNumberOfSemesters(courseDTO.getNumberOfSemesters());
        course.setDepartID(courseDTO.getDepartID());
        course.setFee(courseDTO.getFee());
        return course;
    }
    public BadgeDTO getBadgeDTO(Badge badge) throws SQLException{
        BadgeDTO badgeDTO = new BadgeDTO();
        badgeDTO.setCourseID(badge.getCourseID());
        badgeDTO.setCourseName(badge.getCourseName());
        badgeDTO.setBadgeID(badge.getBadgeID());
        badgeDTO.setBadgeNo(badge.getBadgeNo());
        return badgeDTO;
    }
    public Badge getBadge(BadgeDTO badgeDTO) throws SQLException{
        Badge badge = new Badge();
        badge.setCourseID(badgeDTO.getCourseID());
        badge.setCourseName(badgeDTO.getCourseName());
        badge.setBadgeID(badgeDTO.getBadgeID());
        badge.setBadgeNo(badgeDTO.getBadgeNo());
        return badge;
    }
}
