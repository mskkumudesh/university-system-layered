package lk.ijse.education.entity;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@NoArgsConstructor
@Data

public class Department {
    private  String departID;
    private String departName;
    private String headTitle;
    private String departHead;
    private String telephoneNo;
}
