package lk.ijse.education.entity;

import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.sql.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class Enrollment {
    private String enrollmentID;
    private String courseID;
    private String courseName;
    private String badgeID;
    private String studID;
    private Date regiDate;
}
