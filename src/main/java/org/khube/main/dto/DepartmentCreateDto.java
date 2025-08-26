package org.khube.main.dto;

import jakarta.validation.constraints.*;
import lombok.*;
import org.springframework.format.annotation.NumberFormat;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class DepartmentCreateDto {

    @NotBlank(message = "Department name cannot be null")
    @Size(min = 2, max = 50, message = "Department name must be between 2 and 50 characters")
    private String departmentName;

    @NotBlank(message = "Location cannot be null")
    @Size(min = 2, max = 100, message = "Location must be between 2 and 100 characters")
    private String location;

    @NotNull(message = "Number of employees cannot be null")
    private Integer numberOfEmployees;

    @NotBlank(message = "Contact number cannot be blank")
    @Size(min = 10, max = 12, message = "Contact number must be between 10 and 12 characters")
    @Pattern(regexp = "^[0-9]{10}$", message = "Mobile number must be exactly 10 digits")
    @NumberFormat(style = NumberFormat.Style.NUMBER)
    private String contactNumber;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    @Pattern(
            regexp = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$",
            message = "Invalid email address"
    )
    private String email;

    @NotBlank(message = "Description cannot be blank")
    @Size(max = 255, message = "Description must be less than 255 characters")
    private String description;
}
