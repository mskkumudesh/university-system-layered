package lk.ijse.education.entity;

import java.sql.Date;
import lombok.*;
@NoArgsConstructor
@AllArgsConstructor
@Data

public class Employees {
    private String employeeID;
    private String employeeTitle;
    private String employeeName;
    private String departmentID;
    private String jobRoll;
    private Date DOB;
    private String telephoneNo;
    private String employeeAddress;
}
