package lk.ijse.education.entity;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.sql.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class Payment {
    private  String paymentID;
    private  String studID;
    private  String courseID;
    private  String semesterNo;
    private Date date;
    private Double amount;
}
