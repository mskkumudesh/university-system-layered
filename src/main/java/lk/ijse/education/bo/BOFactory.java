package lk.ijse.education.bo;

import lk.ijse.education.bo.custom.impl.*;
public class BOFactory {
    private static BOFactory boFactory;

    private BOFactory() {
    }

    public static BOFactory getInstance() {
        return boFactory == null ? (boFactory = new BOFactory()) : boFactory;
    }

    public <Hello extends SuperBO> Hello getBO(BOTypes boType) {
       return switch (boType){
           case BADGE -> (Hello)new BadgeBOImpl();
           case COURSE -> (Hello)new CourseBOImpl();
           case DEPARTMENT -> (Hello)new DepartmentBOImpl();
           case EMPLOYEE -> (Hello)new EmployeeBOImpl();
           case ENROLLMENT -> (Hello)new EnrollmentBOImpl();
           case MODULE -> (Hello)new ModuleBOImpl();
           case PAYMENT -> (Hello)new PaymentBOImpl();
           case SALARY -> (Hello)new SalaryBOImpl();
           case STUDENT -> (Hello)new StudentBOImpl();
       };
    }
}

