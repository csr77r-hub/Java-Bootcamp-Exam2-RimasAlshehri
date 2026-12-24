package com.example.demo.Model;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Student {

    @NotEmpty(message = "Id should not be empty.")
    private String id;

    @NotEmpty(message = "Name should not be empty.")
    private String name;

    @NotNull(message = "Age should be not empty")
    private int age;

    @NotEmpty(message = "Major should not be empty.")
    private String major;

}
