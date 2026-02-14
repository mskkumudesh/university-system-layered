package lk.ijse.education.dto;

import lombok.*;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Data
public class ModuleDTO {
    private String moduleID;
    private String moduleNo;
    private String moduleName;
    private String semNo;
    private String courseID;
}
