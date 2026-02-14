package lk.ijse.education.entity;

import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class Module {
    private String moduleID;
    private String moduleNo;
    private String moduleName;
    private String semNo;
    private String courseID;
}
