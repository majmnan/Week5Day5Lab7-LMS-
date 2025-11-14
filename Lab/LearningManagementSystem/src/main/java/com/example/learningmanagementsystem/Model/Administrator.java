package com.example.learningmanagementsystem.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class Administrator {
    @NotEmpty(message = "id can't be empty")
    @Pattern(regexp = "\\d{4}", message = "id should be 4 numbers")
    private String id;

    @NotEmpty(message = "first name can't be empty")
    @Size(min = 3, message = "first name should be at least 3 characters")
    @Pattern(regexp = "\\p{L}+", message = "first name should be only letters")
    private String firstName;

    @NotEmpty(message = "last name can't be empty")
    @Size(min = 3, message = "last name should be at least 3 characters")
    @Pattern(regexp = "\\p{L}+", message = "last name should be only letters")
    private String lastName;

    @Positive(message = "administrator's age can't be negative")
    @Min(value = 25, message = "administrator's age can't be less than 25")
    private int age;

    @NotEmpty(message = "role can't be empty")
    @Pattern(regexp = "^(principal|grade coordinator|advisor)$", message = "role should be principal OR grade coordinator OR advisor")
    private String role;

    @DecimalMin(value = "5000.0", message = "Salary can't be less than 5000")
    private double salary;

    @NotEmpty(message = "managed grade can't be empty")
    @Pattern(regexp = "^(general|grade 1|grade 2|grade 3)$")
    private String managedGrade;

    @NotNull(message = "hire date can't be null")
    @PastOrPresent(message = "hire date can't be in the future")
    private LocalDate hireDate;


}
