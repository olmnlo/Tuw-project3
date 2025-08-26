package org.example.sambank.DTO;

import jakarta.persistence.Column;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class EmployeeDTO {

    @NotEmpty(message = "username is required")
    @Size(min = 4,max = 10, message = "username length max is 10 min 4")
    private String username;

    @NotEmpty(message = "password is required")
    private String password;

    @NotEmpty(message = "name is required")
    @Size(min = 2, max = 20 , message = "name max length 20, min 2")
    private String name;

    @NotEmpty(message = "email is required")
    @Email(message = "email must be valid email")
    @Size(min = 2, max = 20 , message = "email max length 20, min 2")
    private String email;

    @NotEmpty(message = "position is required")
    private String position;

    @NotNull(message = "salary is required")
    @PositiveOrZero(message = "salary must be 0 or more")
    private Double salary;
}
