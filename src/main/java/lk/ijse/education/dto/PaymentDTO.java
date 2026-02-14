package lk.ijse.education.dto;

import lombok.*;

import java.sql.Date;

@Setter
@Getter
@ToString
@NoArgsConstructor
@AllArgsConstructor

public class PaymentDTO {
    private  String paymentID;
    private  String studID;
    private  String courseID;
    private  String semesterNo;
    private Date date;
    private Double amount;
}
