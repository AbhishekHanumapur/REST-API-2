package com.example.employee.Repository;

import com.example.employee.EmployeeDTO.EmployeeDTO;
import com.example.employee.Model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface EmployeeRepo extends JpaRepository<Employee,Long > {

    List<Employee> getByDept(String dept);

    @Query("select e from Employee e where e.age >=:age")
    List<Employee> getByAge(@Param("age") int age);

    @Query("select e from Employee e where e.salary >=:salary")
    List<Employee> getBYSalary(@Param("salary") Long salary);
}
