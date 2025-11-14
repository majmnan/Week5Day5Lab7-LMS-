package com.example.learningmanagementsystem.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Course {

    @NotEmpty(message = "Course code can't be empty")
    @Pattern(regexp = "^[A-Z]{4}\\d{3}", message = "Course code must be 4 Capital Letters followed by 3 Numbers like ABCD123")
    private String courseCode;

    @NotEmpty(message = "title can't be empty")
    @Size(min = 4, message = "title size can't be less than 4 character")
    @Pattern(regexp = "^[A-Za-z ]+$", message = "title should has only letters")
    private String title;

    @NotEmpty(message = "category can't be empty")
    @Pattern(regexp = "^(math|science|language|tech)$")
    private String category;

    @NotNull(message = "weight can't be null")
    @Positive(message = "weight should be positive")
    @Max(value = 10, message = "max weight is 10")
    private int weight; //number of classes in the week

    @NotEmpty(message = "status can't be empty")
    @Pattern(regexp = "^(active|inactive)$")
    private String status;



}
