package com.example.employee.Service;

import com.example.employee.Model.Employee;
import com.example.employee.Repository.EmpRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmpService {
    @Autowired
    private EmpRepo repo;

    public Employee addEmp(Employee employee){
        return repo.save(employee);
    }

    public List<Employee> getEmp(){
        return repo.findAll();
    }

    public void delete(Long id){
        repo.deleteById(id);
    }
}
