package lk.ijse.education.entity;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@NoArgsConstructor
@Data

public class Course {
    private String courseID;
    private String courseName;
    private String duration;
    private String numberOfSemesters;
    private String departID;
    private Double fee;
}
