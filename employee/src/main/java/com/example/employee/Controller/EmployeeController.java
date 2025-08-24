package com.example.employee.Controller;

import com.example.employee.EmployeeDTO.EmployeeDTO;
import com.example.employee.Model.Employee;
import com.example.employee.Service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.graphql.GraphQlProperties;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employees")

public class EmployeeController {
    @Autowired
    private EmployeeService service;
    @PostMapping
    public ResponseEntity<Employee>  add(@Valid @RequestBody Employee employee){
         Employee add=service.Add(employee);

         return new ResponseEntity<>(add, HttpStatus.CREATED);
    }

    @GetMapping("/getByDept")
    public List<EmployeeDTO> getByDept(@RequestParam String dept)
    {
        return service.getByDept(dept);
    }

    @GetMapping("/getByAge")
    public List<EmployeeDTO> getByAge(@RequestParam int age)
    {
        return service.getByAge(age);
    }

    @GetMapping("/getBySalary")
    public List<EmployeeDTO> getBySalary(@RequestParam Long salary)
    {
        return service.getBySalary(salary);
    }

    @GetMapping
    public List<EmployeeDTO> get(){
        return service.getAll();
    }

    @GetMapping("/{id}")
    public EmployeeDTO getById(@PathVariable Long id){
        return service.getById(id);
    }

    @PutMapping("/{id}")
     public ResponseEntity<Employee> update(@PathVariable Long id,@Valid@RequestBody EmployeeDTO employeeDTO){
        Employee update=service.update(id,employeeDTO);

        if(update!=null){
            return ResponseEntity.ok(update);
        }
        return ResponseEntity.notFound().build();

    }
    @DeleteMapping("/{id}")
     public  String delete(Long id){
        service.Delete(id);
        return " deleted Successfully "+id;
     }

}
