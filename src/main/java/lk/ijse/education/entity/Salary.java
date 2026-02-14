package lk.ijse.education.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data

public class Salary {
    private  String salaryID;
    private  String employeeID;
    private  Double amount;
    private  String date;
    private String month;
    private String payMethod;
}
