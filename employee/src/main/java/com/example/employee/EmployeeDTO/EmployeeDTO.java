package com.example.employee.EmployeeDTO;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor

public class EmployeeDTO {

    private Long id;

    @NotBlank(message = "name should not be blank")

    private  String name;

    @Min(value =18,message = "Age should be At least 18 ")
    private int age;

    @NotBlank(message = "dept should not be blank")
    private  String dept;




}
