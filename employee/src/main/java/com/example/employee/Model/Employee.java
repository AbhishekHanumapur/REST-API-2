package com.example.employee.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Entity
@Data
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "name should not be blank")
    private  String name;

    @Min(value =18,message = "Age should be At least 18 ")
    private int age;

    @NotBlank(message = "name should not be blank")
    private  String dept;

    @Min(value = 0,message = "should not be negative")
    @Max(value = 10000,message = "should be less than 10k")
    private  Long salary;

}
