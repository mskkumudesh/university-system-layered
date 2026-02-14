package lk.ijse.education.entity;

import lombok.*;

import java.sql.Date;

@AllArgsConstructor
@NoArgsConstructor
@Data

public class Student {
    private String studID;
    private String studName;
    private Date DOB;
    private String studAddress;
    private String NIC;
    private String telephone;
}
