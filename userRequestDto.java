package com.gt.employee.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

//import jakarta.validation.constraints.*;
@Data
@Getter
@Setter
@AllArgsConstructor
public class userRequestDto
{
    @NotBlank(message = "Name is required")

    private String name;

   @Email(message = "Invalid email format")
    @NotBlank(message = "Email is required")
    private String email;

    @Min(value = 18, message = "Age must be >= 18")
    private Integer age;
}
