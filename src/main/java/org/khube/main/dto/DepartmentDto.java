package org.khube.main.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class DepartmentDto {

    private Long departmentId;
    private String departmentName;
    private String location;
    private Integer numberOfEmployees;
    private String contactNumber;
    private String email;
    private String description;
}
