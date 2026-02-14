package lk.ijse.education.dao;

import lk.ijse.education.dao.custom.impl.*;

public class DAOFactory {
    private static DAOFactory daoFactory ;

    private DAOFactory() {}
    public static DAOFactory getInstance() {return daoFactory==null?daoFactory=new DAOFactory():daoFactory;}

    public <T extends SuperDAO> T getDAO(DAOTYPES daotype) {
        return switch (daotype){
            case BADGE -> (T) new BadgeDAOImpl();
            case COURSE -> (T) new CourseDAOImpl();
            case DEPARTMENT -> (T) new DepartmentDAOImpl();
            case EMPLOYEE -> (T) new EmployeeDAOImpl();
            case ENROLLMENT -> (T) new EnrollmentDAOImpl();
            case MODULE -> (T) new ModuleDAOImpl();
            case PAYMENT -> (T) new PaymentDAOImpl();
            case QUERY -> (T) new QueryDAOImpl();
            case SALARY -> (T) new SalaryDAOImpl();
            case STUDENT -> (T) new StudentDAOImpl();
        };
    }
}
