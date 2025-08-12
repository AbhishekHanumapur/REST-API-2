package com.example.employee.Controller;

import com.example.employee.Model.Employee;
import com.example.employee.Service.EmpService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/emp")
public class EmpController {
    @Autowired
    private EmpService service;

    @PostMapping
    public Employee Add(@RequestBody Employee employee){
        return service.addEmp(employee);
    }
@GetMapping
    public List<Employee> get(){
        return  service.getEmp();
    }
@DeleteMapping("/{id}")
    public void Delete(@PathVariable Long id){
        service.delete(id);
    }




}
