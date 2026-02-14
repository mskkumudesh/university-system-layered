package lk.ijse.education.entity;

import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data

public class Badge {
    private String courseID;
    private String courseName;
    private String badgeID;
    private String badgeNo;
}
